package com.hoanglinh.spring_boot_template.services;

import com.hoanglinh.spring_boot_template.constants.AppConstants;
import com.hoanglinh.spring_boot_template.dto.DictionaryApiResponse;
import com.hoanglinh.spring_boot_template.dto.VocabularyRequest;
import com.hoanglinh.spring_boot_template.dto.VocabularyResponse;
import com.hoanglinh.spring_boot_template.exceptions.ApplicationException;
import com.hoanglinh.spring_boot_template.mappers.VocabularyMapper;
import com.hoanglinh.spring_boot_template.models.Vocabulary;
import com.hoanglinh.spring_boot_template.repositories.VocabularyRepository;
import com.opencsv.bean.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;

@Service
@RequiredArgsConstructor
@Log4j2
public class VocabularyService {

    private final VocabularyRepository vocabularyRepository;
    private final VocabularyMapper vocabularyMapper;
    private final DictionaryApiService dictionaryApiService;

    @Value("${csv.import.max-size:10485760}") // 10MB default
    private long maxCsvFileSize;

    @Transactional
    public VocabularyResponse createVocabulary(VocabularyRequest request) {
        if (vocabularyRepository.existsByWordIgnoreCase(request.getWord())) {
            throw new ApplicationException(AppConstants.ERR_VOCABULARY_EXISTS, HttpStatus.CONFLICT);
        }
        Vocabulary vocabulary = vocabularyMapper.toEntity(request);
        Vocabulary saved = vocabularyRepository.save(vocabulary);
        return vocabularyMapper.toResponse(saved);
    }

    public List<VocabularyResponse> getAllVocabularies() {
        return vocabularyRepository.findAll().stream()
                .map(vocabularyMapper::toResponse)
                .collect(Collectors.toList());
    }

    public VocabularyResponse getVocabularyById(UUID id) {
        Vocabulary vocabulary = vocabularyRepository.findById(id)
                .orElseThrow(
                        () -> new ApplicationException(AppConstants.ERR_VOCABULARY_NOT_FOUND, HttpStatus.NOT_FOUND));
        return vocabularyMapper.toResponse(vocabulary);
    }

    @Transactional
    public VocabularyResponse updateVocabulary(UUID id, VocabularyRequest request) {
        Vocabulary vocabulary = vocabularyRepository.findById(id)
                .orElseThrow(
                        () -> new ApplicationException(AppConstants.ERR_VOCABULARY_NOT_FOUND, HttpStatus.NOT_FOUND));

        // Check if updating to a word that already exists (and is not itself)
        if (!vocabulary.getWord().equalsIgnoreCase(request.getWord()) &&
                vocabularyRepository.existsByWordIgnoreCase(request.getWord())) {
            throw new ApplicationException(AppConstants.ERR_WORD_CONFLICT, HttpStatus.CONFLICT);
        }

        vocabularyMapper.updateEntityFromRequest(request, vocabulary);
        Vocabulary updated = vocabularyRepository.save(vocabulary);
        return vocabularyMapper.toResponse(updated);
    }

    @Transactional
    public void deleteVocabulary(UUID id) {
        if (!vocabularyRepository.existsById(id)) {
            throw new ApplicationException(AppConstants.ERR_VOCABULARY_NOT_FOUND, HttpStatus.NOT_FOUND);
        }
        vocabularyRepository.deleteById(id);
    }

    @Transactional
    public VocabularyResponse fetchAndSaveFromDictionaryApi(String word) {
        if (vocabularyRepository.existsByWordIgnoreCase(word)) {
            throw new ApplicationException(AppConstants.ERR_VOCABULARY_EXISTS_LOCAL, HttpStatus.CONFLICT);
        }

        DictionaryApiResponse apiResponse = dictionaryApiService.fetchWordDetails(word);

        // Extract basic data
        String phonetic = apiResponse.getPhonetic();
        if (phonetic == null && apiResponse.getPhonetics() != null && !apiResponse.getPhonetics().isEmpty()) {
            phonetic = apiResponse.getPhonetics().stream()
                    .filter(p -> p.getText() != null)
                    .map(DictionaryApiResponse.Phonetic::getText)
                    .findFirst()
                    .orElse(null);
        }

        String partOfSpeech = null;
        String definition = null;
        String example = null;

        if (apiResponse.getMeanings() != null && !apiResponse.getMeanings().isEmpty()) {
            DictionaryApiResponse.Meaning firstMeaning = apiResponse.getMeanings().getFirst();
            partOfSpeech = firstMeaning.getPartOfSpeech();

            if (firstMeaning.getDefinitions() != null && !firstMeaning.getDefinitions().isEmpty()) {
                DictionaryApiResponse.Definition firstDef = firstMeaning.getDefinitions().getFirst();
                definition = firstDef.getDefinition();
                example = firstDef.getExample();
            }
        }

        if (definition == null) {
            definition = "No definition found"; // default if empty
        }

        Vocabulary vocabulary = Vocabulary.builder()
                .word(apiResponse.getWord())
                .phonetic(phonetic)
                .partOfSpeech(partOfSpeech)
                .definition(definition)
                .exampleSentence(example)
                .build();

        Vocabulary saved = vocabularyRepository.save(vocabulary);
        return vocabularyMapper.toResponse(saved);
    }

    public byte[] exportToCsv() {
        try {
            List<VocabularyResponse> list = getAllVocabularies();
            StringWriter writer = new StringWriter();

            ColumnPositionMappingStrategy<VocabularyResponse> columnPositionMappingStrategyStrategy = new ColumnPositionMappingStrategyBuilder<VocabularyResponse>()
                    .build();
            columnPositionMappingStrategyStrategy.setType(VocabularyResponse.class);

            StatefulBeanToCsv<VocabularyResponse> beanToCsv = new StatefulBeanToCsvBuilder<VocabularyResponse>(writer)
                    .withMappingStrategy(columnPositionMappingStrategyStrategy)
                    .withQuotechar('\"')
                    .withSeparator(',')
                    .build();

            beanToCsv.write(list);
            return writer.toString().getBytes();
        } catch (Exception e) {
            log.error("Failed to export CSV", e);
            throw new ApplicationException(AppConstants.ERR_EXPORT_CSV + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Transactional
    public void importFromCsv(MultipartFile file) {
        if (file.isEmpty()) {
            throw new ApplicationException(AppConstants.ERR_FILE_EMPTY, HttpStatus.BAD_REQUEST);
        }

        // check file is csv
        if (!Objects.equals(file.getContentType(), "text/csv")) {
            throw new ApplicationException(AppConstants.ERR_FILE_TYPE, HttpStatus.BAD_REQUEST);
        }

        // check exceeded file size
        if (file.getSize() > maxCsvFileSize) {
            throw new ApplicationException(AppConstants.ERR_FILE_SIZE, HttpStatus.BAD_REQUEST);
        }

        try (java.io.Reader reader = new InputStreamReader(file.getInputStream())) {
            com.opencsv.bean.CsvToBean<VocabularyResponse> csvToBean = new com.opencsv.bean.CsvToBeanBuilder<VocabularyResponse>(
                    reader)
                    .withType(VocabularyResponse.class)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build();

            List<VocabularyResponse> responses = csvToBean.parse();
            for (VocabularyResponse res : responses) {
                if (!vocabularyRepository.existsByWordIgnoreCase(res.getWord())) {
                    Vocabulary vocabulary = Vocabulary.builder()
                            .word(res.getWord())
                            .phonetic(res.getPhonetic())
                            .partOfSpeech(res.getPartOfSpeech())
                            .definition(res.getDefinition())
                            .exampleSentence(res.getExampleSentence())
                            .build();
                    vocabularyRepository.save(vocabulary);
                }
            }
        } catch (Exception e) {
            throw new ApplicationException(AppConstants.ERR_PARSE_CSV + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}
