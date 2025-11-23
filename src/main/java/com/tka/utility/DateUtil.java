package com.tka.utility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    // Format LocalDateTime to a readable string
    public static String formatDate(LocalDateTime dateTime) {
        return dateTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    // Parse string to LocalDateTime
    public static LocalDateTime parseDate(String dateStr) {
        return LocalDateTime.parse(dateStr, DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    // Get current timestamp
    public static LocalDateTime now() {
        return LocalDateTime.now();
    }

    // Compare two dates (returns true if first is before second)
    public static boolean isBefore(LocalDateTime d1, LocalDateTime d2) {
        return d1.isBefore(d2);
    }

    // Compare two dates (returns true if first is after second)
    public static boolean isAfter(LocalDateTime d1, LocalDateTime d2) {
        return d1.isAfter(d2);
    }

    // Add days to a date
    public static LocalDateTime addDays(LocalDateTime date, int days) {
        return date.plusDays(days);
    }

    // Subtract days from a date
    public static LocalDateTime subtractDays(LocalDateTime date, int days) {
        return date.minusDays(days);
    }
}