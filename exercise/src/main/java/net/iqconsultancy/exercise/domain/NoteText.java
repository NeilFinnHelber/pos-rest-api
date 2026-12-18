package net.iqconsultancy.exercise.domain;

import net.iqconsultancy.exercise.common.SingleValue;

public record NoteText(String value) implements SingleValue<String> {
    public NoteText {
        if (value == null || value.isBlank() || value.length() > 1000) {
            throw new IllegalArgumentException("NoteText must not be blank and at most 1000 characters long");
        }
    }
}
