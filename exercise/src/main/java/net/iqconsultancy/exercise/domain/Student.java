package net.iqconsultancy.exercise.domain;

import net.iqconsultancy.exercise.common.refs.StudentRef;
import net.iqconsultancy.exercise.common.valueobjects.PostalAddress;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/** Aggregate root. */
@Getter
@EqualsAndHashCode(of = "id")
public class Student {

    private final StudentId id;
    private final StudentRef ref;
    private final StudentFirstName firstName;
    private final StudentLastName lastName;
    private final StudentEmail email;
    private final CompanyName company;                 // optional
    private final StudentPhone phone;                  // optional
    private final PostalAddress homeAddress;
    private final PostalAddress correspondenceAddress; // optional
    private final LocalDate registeredOn;
    private final StudentStatusEnum status;
    private final boolean active;
    private final List<StudentNote> notes;

    @Builder
    private Student(StudentId id, StudentRef ref, StudentFirstName firstName, StudentLastName lastName,
                    StudentEmail email, CompanyName company, StudentPhone phone,
                    PostalAddress homeAddress, PostalAddress correspondenceAddress,
                    LocalDate registeredOn, StudentStatusEnum status, Boolean active,
                    List<StudentNote> notes) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.ref = Objects.requireNonNull(ref, "ref must not be null");
        this.firstName = Objects.requireNonNull(firstName, "firstName must not be null");
        this.lastName = Objects.requireNonNull(lastName, "lastName must not be null");
        this.email = Objects.requireNonNull(email, "email must not be null");
        this.company = company;
        this.phone = phone;
        this.homeAddress = Objects.requireNonNull(homeAddress, "homeAddress must not be null");
        this.correspondenceAddress = correspondenceAddress;
        this.registeredOn = Objects.requireNonNull(registeredOn, "registeredOn must not be null");
        this.status = Objects.requireNonNull(status, "status must not be null");
        this.active = active == null || active;        // D[true]
        this.notes = notes == null ? List.of() : List.copyOf(notes);
    }
}
