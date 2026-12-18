package net.iqconsultancy.exercise.domain;

import net.iqconsultancy.exercise.common.SingleValue;

public record StudentPhone(String value) implements SingleValue<String> {
    public StudentPhone {
        if (value == null || value.isBlank() || value.length() > 20) {
            throw new IllegalArgumentException("StudentPhone must not be blank and at most 20 characters long");
        }
    }
}
