package com.farhaan.studentapi.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Validated request payload for creating or updating a student.
 */
public record StudentRequest(
        @NotBlank(message = "Full name is required")
        @Size(min = 2, max = 100, message = "Full name must be 2 to 100 characters")
        String fullName,

        @NotBlank(message = "Email is required")
        @Email(message = "Provide a valid email address")
        @Size(max = 150)
        String email,

        @NotBlank(message = "Course is required")
        @Size(max = 80)
        String course,

        @NotNull(message = "Graduation year is required")
        @Min(value = 2000, message = "Graduation year must be >= 2000")
        @Max(value = 2035, message = "Graduation year must be <= 2035")
        Integer graduationYear,

        @NotNull(message = "CGPA is required")
        @DecimalMin(value = "0.0", message = "CGPA must be >= 0.0")
        @DecimalMax(value = "10.0", message = "CGPA must be <= 10.0")
        Double cgpa
) {}
