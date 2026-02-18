package com.school.school_management.dto.teacher;

import com.school.school_management.model.AdditionalResponsibilities;
import com.school.school_management.model.Subject;

import java.time.LocalDate;
import java.util.List;

public record TeacherResponse(
    Long id,
    String firstName,
    String lastName,
    String email,
    LocalDate dateOfBirth,
    String phoneNumber,
    String address,
    List<Subject> subject,
    Integer yearsOfExperience,
    AdditionalResponsibilities additionalResponsibilities
) {
}
