package net.iqconsultancy.exercise.refs;

import net.iqconsultancy.exercise.common.SingleValue;

public record StudentRef(String value) implements SingleValue<String> {
    public StudentRef {
        if (value == null || value.isBlank() || value.length() > 14) {
            throw new IllegalArgumentException("StudentRef must not be blank and at most 14 characters long");
        }
    }
}
