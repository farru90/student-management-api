package com.farhaan.studentapi.service;

import com.farhaan.studentapi.dto.StudentRequest;
import com.farhaan.studentapi.dto.StudentResponse;
import com.farhaan.studentapi.entity.Student;
import com.farhaan.studentapi.exception.DuplicateEmailException;
import com.farhaan.studentapi.exception.ResourceNotFoundException;
import com.farhaan.studentapi.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Default transactional service handling student validation, mapping, and persistence.
 */
@Service
@Transactional(readOnly = true)
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public StudentResponse create(StudentRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        if (repository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new DuplicateEmailException("A student with email '" + normalizedEmail + "' already exists");
        }
        Student student = new Student();
        applyRequest(student, request, normalizedEmail);
        return StudentResponse.fromEntity(repository.save(student));
    }

    @Override
    public StudentResponse getById(Long id) {
        return StudentResponse.fromEntity(findOrThrow(id));
    }

    @Override
    public Page<StudentResponse> list(String course, String query, Pageable pageable) {
        String cleanCourse = normalizeBlank(course);
        String cleanQuery = normalizeBlank(query);
        return repository.searchStudents(cleanCourse, cleanQuery, pageable)
                .map(StudentResponse::fromEntity);
    }

    @Override
    @Transactional
    public StudentResponse update(Long id, StudentRequest request) {
        Student student = findOrThrow(id);
        String normalizedEmail = request.email().trim().toLowerCase();
        if (repository.existsByEmailIgnoreCaseAndIdNot(normalizedEmail, id)) {
            throw new DuplicateEmailException("A student with email '" + normalizedEmail + "' already exists");
        }
        applyRequest(student, request, normalizedEmail);
        return StudentResponse.fromEntity(repository.save(student));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Student student = findOrThrow(id);
        repository.delete(student);
    }

    private Student findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    private void applyRequest(Student student, StudentRequest request, String normalizedEmail) {
        student.setFullName(request.fullName().trim());
        student.setEmail(normalizedEmail);
        student.setCourse(request.course().trim());
        student.setGraduationYear(request.graduationYear());
        student.setCgpa(request.cgpa());
    }

    private String normalizeBlank(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }
}
