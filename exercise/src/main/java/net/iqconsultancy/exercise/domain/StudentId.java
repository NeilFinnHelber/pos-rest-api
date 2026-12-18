package net.iqconsultancy.exercise.domain;


import net.iqconsultancy.exercise.EntityId;

public record StudentId(Long value) implements EntityId<Long> {
    public StudentId {
        if (value == null) {
            throw new IllegalArgumentException("StudentId must not be null");
        }
    }
}
