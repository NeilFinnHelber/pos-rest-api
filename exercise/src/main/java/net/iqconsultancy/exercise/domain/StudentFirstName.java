package net.iqconsultancy.exercise.domain;

import net.iqconsultancy.exercise.common.SingleValue;

public record StudentFirstName(String value) implements SingleValue<String> {
    public StudentFirstName {
        if (value == null || value.isBlank() || value.length() > 60) {
            throw new IllegalArgumentException("StudentFirstName must not be blank and at most 60 characters long");
        }
    }
}
