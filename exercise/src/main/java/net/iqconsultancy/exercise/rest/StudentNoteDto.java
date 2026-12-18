package net.iqconsultancy.exercise.rest;

import net.iqconsultancy.exercise.students.domain.StudentNote;
import net.iqconsultancy.exercise.students.domain.StudentNoteKindEnum;

import java.time.LocalDateTime;

public record StudentNoteDto(StudentNoteKindEnum kind, String text, LocalDateTime recordedAt) {

    public static StudentNoteDto from(StudentNote n) {
        return new StudentNoteDto(n.getKind(), n.getText().value(), n.getRecordedAt());
    }
}
