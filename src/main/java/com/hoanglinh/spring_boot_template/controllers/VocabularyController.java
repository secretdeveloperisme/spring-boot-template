package com.hoanglinh.spring_boot_template.controllers;

import com.hoanglinh.spring_boot_template.constants.AppConstants;
import com.hoanglinh.spring_boot_template.dto.ApiResponse;
import com.hoanglinh.spring_boot_template.dto.VocabularyRequest;
import com.hoanglinh.spring_boot_template.dto.VocabularyResponse;
import com.hoanglinh.spring_boot_template.services.VocabularyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/vocabularies")
@RequiredArgsConstructor
@Tag(name = "Vocabulary Controller", description = "Endpoints for managing English vocabulary operations")
public class VocabularyController {

    private final VocabularyService vocabularyService;

    @Operation(summary = "Create a new vocabulary", description = "Adds a new vocabulary entry to the database manually.")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Vocabulary created successfully")
    @PostMapping
    public ResponseEntity<ApiResponse<VocabularyResponse>> createVocabulary(
            @Valid @RequestBody VocabularyRequest request) {
        VocabularyResponse response = vocabularyService.createVocabulary(request);
        return new ResponseEntity<>(ApiResponse.success(response, AppConstants.MSG_VOCABULARY_CREATED),
                HttpStatus.CREATED);
    }

    @Operation(summary = "Get all vocabularies", description = "Retrieves a list of all vocabulary entries.")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Vocabularies fetched successfully")
    @GetMapping
    public ResponseEntity<ApiResponse<List<VocabularyResponse>>> getAllVocabularies() {
        List<VocabularyResponse> response = vocabularyService.getAllVocabularies();
        return ResponseEntity.ok(ApiResponse.success(response, AppConstants.MSG_VOCABULARIES_FETCHED));
    }

    @Operation(summary = "Get a vocabulary by ID", description = "Retrieves details of a specific vocabulary entry by its UUID.")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Vocabulary fetched successfully")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Vocabulary not found")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<VocabularyResponse>> getVocabularyById(
            @Parameter(description = "UUID of the vocabulary", example = "123e4567-e89b-12d3-a456-426614174000") @PathVariable UUID id) {
        VocabularyResponse response = vocabularyService.getVocabularyById(id);
        return ResponseEntity.ok(ApiResponse.success(response, AppConstants.MSG_VOCABULARY_FETCHED));
    }

    @Operation(summary = "Update a vocabulary", description = "Updates an existing vocabulary entry identified by UUID.")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Vocabulary updated successfully")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Vocabulary not found")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Another vocabulary with this word already exists")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<VocabularyResponse>> updateVocabulary(
            @Parameter(description = "UUID of the vocabulary to update") @PathVariable UUID id,
            @Valid @RequestBody VocabularyRequest request) {
        VocabularyResponse response = vocabularyService.updateVocabulary(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, AppConstants.MSG_VOCABULARY_UPDATED));
    }

    @Operation(summary = "Delete a vocabulary", description = "Removes a vocabulary entry from the database by its UUID.")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Vocabulary deleted successfully")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Vocabulary not found")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteVocabulary(
            @Parameter(description = "UUID of the vocabulary to delete") @PathVariable UUID id) {
        vocabularyService.deleteVocabulary(id);
        return ResponseEntity.ok(ApiResponse.success(null, AppConstants.MSG_VOCABULARY_DELETED));
    }

    @Operation(summary = "Fetch and save from Dictionary API", description = "Fetches a word's definition from dictionaryapi.dev and saves it to the database.")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Vocabulary fetched from external API and saved successfully")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Word not found in Dictionary API")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Vocabulary already exists in local database")
    @PostMapping("/fetch/{word}")
    public ResponseEntity<ApiResponse<VocabularyResponse>> fetchAndSaveFromDictionaryApi(
            @Parameter(description = "The English word to fetch", example = "hello") @PathVariable String word) {
        VocabularyResponse response = vocabularyService.fetchAndSaveFromDictionaryApi(word);
        return new ResponseEntity<>(
                ApiResponse.success(response, AppConstants.MSG_VOCABULARY_FETCHED_EXTERNAL),
                HttpStatus.CREATED);
    }

    @Operation(summary = "Export vocabularies to CSV", description = "Downloads a CSV file containing all vocabulary entries.")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "CSV downloaded successfully")
    @GetMapping("/export")
    public ResponseEntity<byte[]> exportVocabulariesToCsv() {
        byte[] csvData = vocabularyService.exportToCsv();
        HttpHeaders headers = new HttpHeaders();
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=vocabularies.csv");
        headers.setContentType(MediaType.parseMediaType("text/csv"));
        return new ResponseEntity<>(csvData, headers, HttpStatus.OK);
    }

    @Operation(summary = "Import vocabularies from CSV", description = "Uploads a CSV file to bulk import vocabulary entries.")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Vocabularies imported successfully")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid CSV file or parsing error")
    @PostMapping(value = "/import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<Void>> importVocabulariesFromCsv(
            @Parameter(description = "CSV file to import") @RequestParam("file") MultipartFile file) {
        vocabularyService.importFromCsv(file);
        return ResponseEntity.ok(ApiResponse.success(null, AppConstants.MSG_VOCABULARIES_IMPORTED));
    }
}
