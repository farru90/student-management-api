package com.farhaan.studentapi.service;

import com.farhaan.studentapi.dto.StudentRequest;
import com.farhaan.studentapi.dto.StudentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Business contract for student CRUD and search operations.
 */
public interface StudentService {
    StudentResponse create(StudentRequest request);
    StudentResponse getById(Long id);
    Page<StudentResponse> list(String course, String query, Pageable pageable);
    StudentResponse update(Long id, StudentRequest request);
    void delete(Long id);
}
