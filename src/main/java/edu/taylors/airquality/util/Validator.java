package edu.taylors.airquality.util;

/** Input validation helpers; every check throws IllegalArgumentException on failure. */
public final class Validator {
    private Validator() {
    }

    /** Returns the text unchanged if it is not null or blank. */
    public static String requireNonBlank(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value;
    }

    /** Returns the text unchanged if it is not blank and at most maxLength characters. */
    public static String requireWithinLength(String value, String field, int maxLength) {
        requireNonBlank(value, field);
        if (value.length() > maxLength) {
            throw new IllegalArgumentException(field + " must be at most " + maxLength + " characters");
        }
        return value;
    }

    /** Returns the number unchanged if it lies in the inclusive range. */
    public static int requireInRange(int value, String field, int min, int max) {
        if (value < min || value > max) {
            throw new IllegalArgumentException(field + " must be between " + min + " and " + max);
        }
        return value;
    }
}
