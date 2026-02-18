package com.school.school_management.service.impl;

import com.school.school_management.entity.Student;
import com.school.school_management.repository.StudentRepository;
import com.school.school_management.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

  @Autowired
  private StudentRepository studentRepository;

  /**
   * @return
   */
  @Override
  public List<Student> getAllStudents() {
    return studentRepository.findAll();
  }

  /**
   * @param id
   * @return
   */
  @Override
  public Optional<Student> getStudentById(Long id) {
    return studentRepository.findById(id);
  }

  /**
   * @param studentDetails
   * @return
   */
  @Override
  public Student createStudent(Student studentDetails) {
    Objects.requireNonNull(studentDetails, "Student details cannot be null.");
    if(studentRepository.existsByEmail(studentDetails.getEmail())) {
      throw new IllegalArgumentException("A student with the same email already exists.");
    }
    return studentRepository.save(studentDetails);
  }

  /**
   * @param id
   * @param studentDetails
   * @return
   */
  @Override
  public Student updateStudent(Long id, Student studentDetails) {
    Student existingStudent = studentRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Student with id " + id + " not found."));
    if (studentRepository.existsByEmail(studentDetails.getEmail()) && !existingStudent.getEmail().equals(studentDetails.getEmail())) {
      throw new IllegalArgumentException("A student with the same email already exists.");
    }
    existingStudent.setFirstName(studentDetails.getFirstName());
    existingStudent.setLastName(studentDetails.getLastName());
    existingStudent.setEmail(studentDetails.getEmail());
    existingStudent.setDateOfBirth(studentDetails.getDateOfBirth());
    existingStudent.setAddress(studentDetails.getAddress());
    existingStudent.setPhoneNumber(studentDetails.getPhoneNumber());

    return studentRepository.save(existingStudent);
  }

  /**
   * @param id
   */
  @Override
  public void deleteStudent(Long id) {
    Student existingStudent = studentRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Student with id " + id + " not found."));
    studentRepository.delete(existingStudent);
  }

  /**
   * @param email
   * @return
   */
  @Override
  public Optional<Student> getStudentByEmail(String email) {
    return studentRepository.findByEmail(email);
  }

  /**
   * @param lastName
   * @return
   */
  @Override
  public List<Student> getStudentsByLastName(String lastName) {
    return studentRepository.findByLastName(lastName);
  }

  /**
   * @param firstName
   * @return
   */
  @Override
  public List<Student> getStudentsByFirstName(String firstName) {
    return studentRepository.findByFirstName(firstName);
  }

  /**
   * @param firstName
   * @param lastName
   * @return
   */
  @Override
  public List<Student> getStudentsByFirstNameAndLastName(String firstName, String lastName) {
    return studentRepository.findByFirstNameAndLastName(firstName, lastName);
  }
}
