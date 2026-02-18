package com.school.school_management.service;

import com.school.school_management.dto.student.StudentCreateRequest;
import com.school.school_management.dto.student.StudentResponse;
import com.school.school_management.dto.student.StudentUpdateRequest;

import java.util.List;
import java.util.Optional;

public interface StudentService {

  List<StudentResponse> getAllStudents();

  Optional<StudentResponse> getStudentById(Long id);

  StudentResponse createStudent(StudentCreateRequest request);

  StudentResponse updateStudent(Long id, StudentUpdateRequest request);

  void deleteStudent(Long id);

  Optional<StudentResponse> getStudentByEmail(String email);

  List<StudentResponse> getStudentsByLastName(String lastName);

  List<StudentResponse> getStudentsByFirstName(String firstName);

  List<StudentResponse> getStudentsByFirstNameAndLastName(String firstName, String lastName);
}
