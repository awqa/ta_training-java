package com.epam.training.student_mark_artemenko.config;

public enum Browser {
    CHROME, FIREFOX;

    public static Browser from(String value) {
        try {
            return valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unsupported browser: " + value);
        }
    }
}
