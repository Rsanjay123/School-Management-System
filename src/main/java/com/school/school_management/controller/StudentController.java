package com.school.school_management.controller;

import com.school.school_management.dto.student.StudentCreateRequest;
import com.school.school_management.dto.student.StudentResponse;
import com.school.school_management.dto.student.StudentUpdateRequest;
import com.school.school_management.exception.ResourceNotFoundException;
import com.school.school_management.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Student Management", description = "APIs for managing students")
public class StudentController {

  @Autowired
  private StudentService studentService;


  @Operation(summary = "Get all students", description = "Retrieve a list of all students")
  @ApiResponse(responseCode = "200", description = "Successfully retrieved list")
  @GetMapping
  public ResponseEntity<List<StudentResponse>> getAllStudents() {
    List<StudentResponse> students = studentService.getAllStudents();
    return ResponseEntity.ok(students);
  }

  @Operation(summary = "Get students by first and last name", description = "Find all students with a given first and last name")
  @GetMapping("/search")
  public ResponseEntity<List<StudentResponse>> getStudentsByFirstNameAndLastName(
      @RequestParam String firstName, @RequestParam String lastName) {
    List<StudentResponse> students = studentService.getStudentsByFirstNameAndLastName(firstName, lastName);
    return ResponseEntity.ok(students);
  }

  @Operation(summary = "Get student by ID", description = "Retrieve a student by their ID")
  @ApiResponse(responseCode = "200", description = "Student found")
  @ApiResponse(responseCode = "404", description = "Student not found")
  @GetMapping("/{id}")
  public ResponseEntity<StudentResponse> getStudentById(@PathVariable Long id) {
    StudentResponse student = studentService.getStudentById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " not found."));
    return ResponseEntity.ok(student);
  }

    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(@RequestBody @Valid StudentCreateRequest request) {
        StudentResponse createdStudent = studentService.createStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(@PathVariable Long id, @RequestBody @Valid StudentUpdateRequest request) {
        StudentResponse updatedStudent = studentService.updateStudent(id, request);
        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

  @Operation(summary = "Get student by email", description = "Find a student by their email address")
  @GetMapping("/email/{email}")
  public ResponseEntity<StudentResponse> getStudentByEmail(@PathVariable String email) {
    StudentResponse student = studentService.getStudentByEmail(email)
        .orElseThrow(() -> new ResourceNotFoundException("Student with email " + email + " not found."));
    return ResponseEntity.ok(student);
  }

  @Operation(summary = "Get students by first name", description = "Find all students with a given first name")
  @GetMapping("/firstname/{firstName}")
  public ResponseEntity<List<StudentResponse>> getStudentsByFirstName(@PathVariable String firstName) {
    List<StudentResponse> students = studentService.getStudentsByFirstName(firstName);
    return ResponseEntity.ok(students);
  }

  @Operation(summary = "Get students by last name", description = "Find all students with a given last name")
  @GetMapping("/lastname/{lastName}")
  public ResponseEntity<List<StudentResponse>> getStudentsByLastName(@PathVariable String lastName) {
    List<StudentResponse> students = studentService.getStudentsByLastName(lastName);
    return ResponseEntity.ok(students);
  }
}
