package com.school.school_management.mapper;

import com.school.school_management.dto.teacher.TeacherCreateRequest;
import com.school.school_management.dto.teacher.TeacherResponse;
import com.school.school_management.dto.teacher.TeacherUpdateRequest;
import com.school.school_management.entity.Teacher;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class TeacherMapper {

  public Teacher toEntity(TeacherCreateRequest req) {
    Teacher t = new Teacher();
    t.setFirstName(req.firstName());
    t.setLastName(req.lastName());
    t.setEmail(req.email());
    t.setDateOfBirth(req.dateOfBirth());
    t.setPhoneNumber(req.phoneNumber());
    t.setAddress(req.address());
    t.setSubject(req.subject() != null ? req.subject() : new ArrayList<>());
    t.setYearsOfExperience(req.yearsOfExperience());
    t.setAdditionalResponsibilities(req.additionalResponsibilities());
    return t;
  }

  public void updateEntity(Teacher entity, TeacherUpdateRequest req) {
    entity.setFirstName(req.firstName());
    entity.setLastName(req.lastName());
    entity.setEmail(req.email());
    entity.setDateOfBirth(req.dateOfBirth());
    entity.setPhoneNumber(req.phoneNumber());
    entity.setAddress(req.address());
    entity.setSubject(req.subject() != null ? req.subject() : new ArrayList<>());
    entity.setYearsOfExperience(req.yearsOfExperience());
    entity.setAdditionalResponsibilities(req.additionalResponsibilities());
  }

  public TeacherResponse toResponse(Teacher t) {
    return new TeacherResponse(
        t.getId(),
        t.getFirstName(),
        t.getLastName(),
        t.getEmail(),
        t.getDateOfBirth(),
        t.getPhoneNumber(),
        t.getAddress(),
        t.getSubject(),
        t.getYearsOfExperience(),
        t.getAdditionalResponsibilities()
    );
  }
}
