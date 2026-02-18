package com.school.school_management.service;

import com.school.school_management.entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {

  List<Student> getAllStudents();

  Optional<Student> getStudentById(Long id);

  Student createStudent(Student studentDetails);

  Student updateStudent(Long id, Student studentDetails);

  void deleteStudent(Long id);

  Optional<Student> getStudentByEmail(String email);

  List<Student> getStudentsByLastName(String lastName);

  List<Student> getStudentsByFirstName(String firstName);

  List<Student> getStudentsByFirstNameAndLastName(String firstName, String lastName);
}
