package com.farhaan.studentapi.repository;

import com.farhaan.studentapi.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Spring Data JPA repository providing CRUD and filtered search queries for students.
 */
public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);

    @Query("""
            SELECT s FROM Student s
            WHERE (:course IS NULL OR LOWER(s.course) = LOWER(:course))
              AND (:query IS NULL
                   OR LOWER(s.fullName) LIKE LOWER(CONCAT('%', :query, '%'))
                   OR LOWER(s.email) LIKE LOWER(CONCAT('%', :query, '%')))
            """)
    Page<Student> searchStudents(
            @Param("course") String course,
            @Param("query") String query,
            Pageable pageable
    );
}
