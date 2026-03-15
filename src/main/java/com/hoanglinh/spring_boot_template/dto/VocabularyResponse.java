package com.hoanglinh.spring_boot_template.dto;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvBindByPosition;
import com.opencsv.bean.CsvDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response object representing a vocabulary entry")
public class VocabularyResponse {

    @Schema(description = "Unique identifier of the vocabulary", example = "123e4567-e89b-12d3-a456-426614174000")
    @CsvBindByPosition(position = 0)
    @CsvBindByName(column = "id")
    private UUID id;
    
    @Schema(description = "The vocabulary word", example = "serendipity")
    @CsvBindByPosition(position = 1)
    @CsvBindByName(column = "word")
    private String word;
    
    @Schema(description = "Phonetic transcription", example = "/ˌsɛrənˈdɪpɪti/")
    @CsvBindByPosition(position = 2)
    @CsvBindByName(column = "phonetic")
    private String phonetic;
    
    @Schema(description = "Part of speech", example = "noun")
    @CsvBindByPosition(position = 3)
    @CsvBindByName(column = "part_of_speech")
    private String partOfSpeech;
    
    @Schema(description = "Meaning of the word", example = "The occurrence and development of events by chance in a happy or beneficial way.")
    @CsvBindByPosition(position = 4)
    @CsvBindByName(column = "definition")
    private String definition;
    
    @Schema(description = "Example sentence", example = "A fortunate stroke of serendipity.")
    @CsvBindByPosition(position = 5)
    @CsvBindByName(column = "example_sentence")
    private String exampleSentence;
    
    @Schema(description = "Creation timestamp")
    @CsvBindByPosition(position = 6)
    @CsvBindByName(column = "created_at")
    @CsvDate("yyyy-MM-dd HH:mm:ss.SSS")
    private LocalDateTime createdAt;
    
    @Schema(description = "Last update timestamp")
    @CsvBindByPosition(position = 7)
    @CsvBindByName(column = "updated_at")
    @CsvDate("yyyy-MM-dd HH:mm:ss.SSS")
    private LocalDateTime updatedAt;
}
