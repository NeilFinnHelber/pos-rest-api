package net.iqconsultancy.exercise.domain;


import net.iqconsultancy.exercise.SingleValue;

public record CompanyName(String value) implements SingleValue<String> {
    public CompanyName {
        if (value == null || value.isBlank() || value.length() > 120) {
            throw new IllegalArgumentException("CompanyName must not be blank and at most 120 characters long");
        }
    }
}
