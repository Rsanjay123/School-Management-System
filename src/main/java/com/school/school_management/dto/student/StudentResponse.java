package com.school.school_management.dto.student;

import java.time.LocalDate;

public record StudentResponse(
    Long id,
    String firstName,
    String lastName,
    String email,
    LocalDate dateOfBirth,
    String phoneNumber,
    String address
) {
}
