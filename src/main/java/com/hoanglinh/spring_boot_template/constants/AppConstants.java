package com.hoanglinh.spring_boot_template.constants;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Common application constants used across services and controllers.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AppConstants {

    // --- API Response Messages ---
    public static final String MSG_VOCABULARY_CREATED = "Vocabulary created successfully";
    public static final String MSG_VOCABULARIES_FETCHED = "Vocabularies fetched successfully";
    public static final String MSG_VOCABULARY_FETCHED = "Vocabulary fetched successfully";
    public static final String MSG_VOCABULARY_UPDATED = "Vocabulary updated successfully";
    public static final String MSG_VOCABULARY_DELETED = "Vocabulary deleted successfully";
    public static final String MSG_VOCABULARY_FETCHED_EXTERNAL = "Vocabulary fetched from external API and saved successfully";
    public static final String MSG_VOCABULARIES_IMPORTED = "Vocabularies imported successfully";

    // --- Error Messages ---
    public static final String ERR_VOCABULARY_EXISTS = "Vocabulary already exists";
    public static final String ERR_VOCABULARY_EXISTS_LOCAL = "Vocabulary already exists in local database";
    public static final String ERR_VOCABULARY_NOT_FOUND = "Vocabulary not found";
    public static final String ERR_WORD_CONFLICT = "Another vocabulary with this word already exists";
    public static final String ERR_FILE_EMPTY = "File is empty";
    public static final String ERR_PARSE_CSV = "Failed to parse CSV: ";
    public static final String ERR_EXPORT_CSV = "Failed to export CSV: ";
    public static final String ERR_FILE_TYPE = "File type is not CSV";
    public static final String ERR_FILE_SIZE = "File size is too large";
}
