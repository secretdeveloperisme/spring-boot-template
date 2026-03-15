package com.hoanglinh.spring_boot_template.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request object for creating or updating a vocabulary entry")
public class VocabularyRequest {

    @NotBlank(message = "Word is required")
    @Schema(description = "The vocabulary word", example = "serendipity")
    private String word;

    @Schema(description = "Phonetic transcription", example = "/ˌsɛrənˈdɪpɪti/")
    private String phonetic;

    @Schema(description = "Part of speech", example = "noun")
    private String partOfSpeech;

    @NotBlank(message = "Definition is required")
    @Schema(description = "Meaning of the word", example = "The occurrence and development of events by chance in a happy or beneficial way.")
    private String definition;

    @Schema(description = "Example sentence using the word", example = "A fortunate stroke of serendipity.")
    private String exampleSentence;
}
