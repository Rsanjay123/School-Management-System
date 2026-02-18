package com.school.school_management.service.impl;

import com.school.school_management.dto.student.StudentCreateRequest;
import com.school.school_management.dto.student.StudentResponse;
import com.school.school_management.dto.student.StudentUpdateRequest;
import com.school.school_management.entity.Student;
import com.school.school_management.exception.DuplicateResourceException;
import com.school.school_management.exception.ResourceNotFoundException;
import com.school.school_management.mapper.StudentMapper;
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

  @Autowired
  private StudentMapper studentMapper;

  @Override
  public List<StudentResponse> getAllStudents() {
    return studentRepository.findAll().stream()
        .map(studentMapper::toResponse)
        .toList();
  }

  @Override
  public Optional<StudentResponse> getStudentById(Long id) {
    return studentRepository.findById(id).map(studentMapper::toResponse);
  }

  @Override
  public StudentResponse createStudent(StudentCreateRequest request) {
    Objects.requireNonNull(request, "Student details cannot be null.");
    if (studentRepository.existsByEmail(request.email())) {
      throw new DuplicateResourceException("A student with the same email already exists.");
    }
    Student student = studentMapper.toEntity(request);
    return studentMapper.toResponse(studentRepository.save(student));
  }

  @Override
  public StudentResponse updateStudent(Long id, StudentUpdateRequest request) {
    Student existingStudent = studentRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " not found."));
    if (studentRepository.existsByEmail(request.email()) && !existingStudent.getEmail().equals(request.email())) {
      throw new DuplicateResourceException("A student with the same email already exists.");
    }
    studentMapper.updateEntity(existingStudent, request);

    return studentMapper.toResponse(studentRepository.save(existingStudent));
  }

  @Override
  public void deleteStudent(Long id) {
    Student existingStudent = studentRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " not found."));
    studentRepository.delete(existingStudent);
  }

  @Override
  public Optional<StudentResponse> getStudentByEmail(String email) {
    return studentRepository.findByEmail(email).map(studentMapper::toResponse);
  }

  @Override
  public List<StudentResponse> getStudentsByLastName(String lastName) {
    return studentRepository.findByLastName(lastName).stream()
        .map(studentMapper::toResponse)
        .toList();
  }

  @Override
  public List<StudentResponse> getStudentsByFirstName(String firstName) {
    return studentRepository.findByFirstName(firstName).stream()
        .map(studentMapper::toResponse)
        .toList();
  }

  @Override
  public List<StudentResponse> getStudentsByFirstNameAndLastName(String firstName, String lastName) {
    return studentRepository.findByFirstNameAndLastName(firstName, lastName).stream()
        .map(studentMapper::toResponse)
        .toList();
  }
}
