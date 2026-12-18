package net.iqconsultancy.exercise.domain;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@EqualsAndHashCode(of = "id")
public class StudentNote {

    private final StudentNoteId id;
    private final StudentNoteKindEnum kind;
    private final NoteText text;
    private final LocalDateTime recordedAt;

    @Builder
    private StudentNote(StudentNoteId id, StudentNoteKindEnum kind, NoteText text, LocalDateTime recordedAt) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.kind = Objects.requireNonNull(kind, "kind must not be null");
        this.text = Objects.requireNonNull(text, "text must not be null");
        this.recordedAt = Objects.requireNonNull(recordedAt, "recordedAt must not be null");
    }
}
