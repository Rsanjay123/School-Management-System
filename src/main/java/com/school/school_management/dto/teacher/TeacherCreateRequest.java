package com.school.school_management.dto.teacher;

import com.school.school_management.model.AdditionalResponsibilities;
import com.school.school_management.model.Subject;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

public record TeacherCreateRequest(
    @NotBlank(message = "First name is required")
    String firstName,

    @NotBlank(message = "Last name is required")
    String lastName,

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    String email,

    LocalDate dateOfBirth,
    String phoneNumber,

    @Size(max = 1000, message = "Address must be <= 1000 characters")
    String address,

    List<Subject> subject,

    @Min(value = 0, message = "Years of experience cannot be negative")
    Integer yearsOfExperience,

    AdditionalResponsibilities additionalResponsibilities
) {
}
