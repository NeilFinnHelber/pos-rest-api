package net.iqconsultancy.exercise.domain;

import net.iqconsultancy.exercise.common.SingleValue;

public record StudentLastName(String value) implements SingleValue<String> {
    public StudentLastName {
        if (value == null || value.isBlank() || value.length() > 60) {
            throw new IllegalArgumentException("StudentLastName must not be blank and at most 60 characters long");
        }
    }
}
