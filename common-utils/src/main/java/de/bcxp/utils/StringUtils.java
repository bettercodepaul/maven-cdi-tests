package de.bcxp.utils;

/**
 * Utility-Klasse für String-Operationen
 */
public class StringUtils {
    
    private StringUtils() {
        // Utility class
    }
    
    public static boolean isNotEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }
    
    public static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
    
    public static String sanitize(String input) {
        if (input == null) {
            return "";
        }
        return input.trim().replaceAll("[^a-zA-Z0-9\\s]", "");
    }
}
