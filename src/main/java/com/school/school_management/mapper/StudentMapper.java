package com.school.school_management.mapper;

import com.school.school_management.dto.student.StudentCreateRequest;
import com.school.school_management.dto.student.StudentResponse;
import com.school.school_management.dto.student.StudentUpdateRequest;
import com.school.school_management.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

  public Student toEntity(StudentCreateRequest req) {
    Student s = new Student();
    s.setFirstName(req.firstName());
    s.setLastName(req.lastName());
    s.setEmail(req.email());
    s.setDateOfBirth(req.dateOfBirth());
    s.setPhoneNumber(req.phoneNumber());
    s.setAddress(req.address());
    return s;
  }

  public void updateEntity(Student entity, StudentUpdateRequest req) {
    entity.setFirstName(req.firstName());
    entity.setLastName(req.lastName());
    entity.setEmail(req.email());
    entity.setDateOfBirth(req.dateOfBirth());
    entity.setPhoneNumber(req.phoneNumber());
    entity.setAddress(req.address());
  }

  public StudentResponse toResponse(Student s) {
    return new StudentResponse(
        s.getId(),
        s.getFirstName(),
        s.getLastName(),
        s.getEmail(),
        s.getDateOfBirth(),
        s.getPhoneNumber(),
        s.getAddress()
    );
  }
}
