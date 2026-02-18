package com.school.school_management.service;

import com.school.school_management.entity.Teacher;
import com.school.school_management.model.AdditionalResponsibilities;
import com.school.school_management.model.Subject;

import java.util.List;
import java.util.Optional;

public interface TeacherService {

  List<Teacher> getAllTeachers();

  Optional<Teacher> getTeacherById(Long id);

  Teacher createTeacher(Teacher teacherDetails);

  Teacher updateTeacher(Long id, Teacher teacherDetails);

  void deleteTeacher(Long id);

  Optional<Teacher> getTeacherByEmail(String email);

  List<Teacher> getTeachersByLastName(String lastName);

  List<Teacher> getTeachersByFirstName(String firstName);

  List<Teacher> getTeachersByFirstNameAndLastName(String firstName, String lastName);

  List<Teacher> getTeachersBySubject(Subject subject);

  List<Teacher> getTeachersByAdditionalResponsibilities(AdditionalResponsibilities additionalResponsibilities);

  List<Teacher> getTeachersByYearsOfExperienceGreaterThanEqual(Integer yearsOfExperience);
}