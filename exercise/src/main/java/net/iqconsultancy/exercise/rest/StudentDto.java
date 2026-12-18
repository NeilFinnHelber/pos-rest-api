package net.iqconsultancy.exercise.rest;

import net.iqconsultancy.exercise.common.SingleValue;
import net.iqconsultancy.exercise.students.domain.Student;
import net.iqconsultancy.exercise.students.domain.StudentStatusEnum;

import java.time.LocalDate;
import java.util.List;

public record StudentDto(
        String ref,
        String firstName,
        String lastName,
        String email,
        String company,
        String phone,
        PostalAddressDto homeAddress,
        PostalAddressDto correspondenceAddress,
        LocalDate registeredOn,
        StudentStatusEnum status,
        boolean active,
        List<StudentNoteDto> notes
) {
    public static StudentDto from(Student s) {
        return new StudentDto(
                s.getRef().value(),
                s.getFirstName().value(),
                s.getLastName().value(),
                s.getEmail().value(),
                valueOf(s.getCompany()),
                valueOf(s.getPhone()),
                PostalAddressDto.from(s.getHomeAddress()),
                PostalAddressDto.from(s.getCorrespondenceAddress()),
                s.getRegisteredOn(),
                s.getStatus(),
                s.isActive(),
                s.getNotes().stream().map(StudentNoteDto::from).toList());
    }

    private static String valueOf(SingleValue<String> v) {
        return v == null ? null : v.value();
    }
}
