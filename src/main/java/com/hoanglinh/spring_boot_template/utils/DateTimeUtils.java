package com.hoanglinh.spring_boot_template.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for common Date and Time operations.
 */
public final class DateTimeUtils {

    private DateTimeUtils() {
        // Restrict instantiation
    }

    public static final String DEFAULT_DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    /**
     * Formats a LocalDateTime object into a string using the default format.
     *
     * @param dateTime The LocalDateTime to format
     * @return Formatted string, or null if the input is null
     */
    public static String format(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DEFAULT_DATETIME_FORMAT);
        return dateTime.format(formatter);
    }
    
    /**
     * Formats a LocalDateTime object using a custom pattern.
     *
     * @param dateTime The LocalDateTime to format
     * @param pattern  The custom format pattern
     * @return Formatted string
     */
    public static String formatAs(LocalDateTime dateTime, String pattern) {
        if (dateTime == null || pattern == null) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return dateTime.format(formatter);
    }
}
