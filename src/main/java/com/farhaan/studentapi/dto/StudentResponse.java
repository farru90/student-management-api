package com.farhaan.studentapi.dto;

import com.farhaan.studentapi.entity.Student;
import java.time.Instant;

/**
 * Outbound API representation decoupling persistence entities from JSON responses.
 */
public record StudentResponse(
        Long id,
        String fullName,
        String email,
        String course,
        Integer graduationYear,
        Double cgpa,
        Instant createdAt,
        Instant updatedAt
) {
    public static StudentResponse fromEntity(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getFullName(),
                student.getEmail(),
                student.getCourse(),
                student.getGraduationYear(),
                student.getCgpa(),
                student.getCreatedAt(),
                student.getUpdatedAt()
        );
    }
}
