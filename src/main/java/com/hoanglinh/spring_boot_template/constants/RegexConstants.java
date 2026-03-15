package com.hoanglinh.spring_boot_template.constants;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Common regular expressions used for validation across the application.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class RegexConstants {

    /**
     * Standard email validation regex.
     */
    public static final String EMAIL_REGEX = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$";

    /**
     * Password validation regex:
     * - At least 8 characters
     * - Contains at least one digit
     * - Contains at least one lower alpha char and one upper alpha char
     * - Contains at least one special char (@#$%)
     * - Does not contain space, tab, etc.
     */
    public static final String PASSWORD_REGEX = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$";
}
