package net.iqconsultancy.exercise.domain;

import net.iqconsultancy.exercise.common.SingleValue;

public record StudentEmail(String value) implements SingleValue<String> {

    private static final String REGEX = "^[\\w.+%-]+@[\\w.-]+\\.[A-Za-z]{2,}$";

    public StudentEmail {
        if (value == null || value.isBlank() || value.length() > 160 || !value.matches(REGEX)) {
            throw new IllegalArgumentException("Invalid email address: " + value);
        }
    }
}
