package com.school.school_management.service;

import com.school.school_management.dto.teacher.TeacherCreateRequest;
import com.school.school_management.dto.teacher.TeacherResponse;
import com.school.school_management.dto.teacher.TeacherUpdateRequest;
import com.school.school_management.model.AdditionalResponsibilities;
import com.school.school_management.model.Subject;

import java.util.List;
import java.util.Optional;

public interface TeacherService {

  List<TeacherResponse> getAllTeachers();

  Optional<TeacherResponse> getTeacherById(Long id);

  TeacherResponse createTeacher(TeacherCreateRequest request);

  TeacherResponse updateTeacher(Long id, TeacherUpdateRequest request);

  void deleteTeacher(Long id);

  Optional<TeacherResponse> getTeacherByEmail(String email);

  List<TeacherResponse> getTeachersByLastName(String lastName);

  List<TeacherResponse> getTeachersByFirstName(String firstName);

  List<TeacherResponse> getTeachersByFirstNameAndLastName(String firstName, String lastName);

  List<TeacherResponse> getTeachersBySubject(Subject subject);

  List<TeacherResponse> getTeachersByAdditionalResponsibilities(AdditionalResponsibilities additionalResponsibilities);

  List<TeacherResponse> getTeachersByYearsOfExperienceGreaterThanEqual(Integer yearsOfExperience);
}
