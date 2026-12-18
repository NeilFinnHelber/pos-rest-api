package net.iqconsultancy.exercise.domain;

import net.iqconsultancy.exercise.EntityId;

public record StudentNoteId(Long value) implements EntityId<Long> {
    public StudentNoteId {
        if (value == null) {
            throw new IllegalArgumentException("StudentNoteId must not be null");
        }
    }
}
