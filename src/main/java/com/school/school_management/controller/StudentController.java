package com.school.school_management.controller;

import com.school.school_management.entity.Student;
import com.school.school_management.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Student Management", description = "APIs for managing students")
public class StudentController {

  @Autowired
  private StudentService studentService;


  @Operation(summary = "Get all students", description = "Retrieve a list of all students")
  @ApiResponse(responseCode = "200", description = "Successfully retrieved list")
  @GetMapping
  public ResponseEntity<List<Student>> getAllStudents() {
    List<Student> students = studentService.getAllStudents();
    return ResponseEntity.ok(students);
  }

  @Operation(summary = "Get students by first and last name", description = "Find all students with a given first and last name")
  @GetMapping("/search")
  public ResponseEntity<List<Student>> getStudentsByFirstNameAndLastName(
      @RequestParam String firstName, @RequestParam String lastName) {
    List<Student> students = studentService.getStudentsByFirstNameAndLastName(firstName, lastName);
    return ResponseEntity.ok(students);
  }

  @Operation(summary = "Get student by ID", description = "Retrieve a student by their ID")
  @ApiResponse(responseCode = "200", description = "Student found")
  @ApiResponse(responseCode = "404", description = "Student not found")
  @GetMapping("/{id}")
  public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
    Optional<Student> student = studentService.getStudentById(id);
    if (student.isPresent()) {
      return ResponseEntity.ok(student.get());
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @Operation(summary = "Create a new student", description = "Add a new student to the system")
  @ApiResponse(responseCode = "201", description = "Student created successfully")
  @ApiResponse(responseCode = "400", description = "Invalid input")
  @PostMapping
  public ResponseEntity<Student> createStudent(@RequestBody @Valid Student student) {
    try {
      Student createdStudent = studentService.createStudent(student);
      return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest().build();
    }
  }

  @Operation(summary = "Update student", description = "Update an existing student's information")
  @ApiResponse(responseCode = "200", description = "Student updated successfully")
  @ApiResponse(responseCode = "404", description = "Student not found")
  @PutMapping("/{id}")
  public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody @Valid Student student) {
    try {
      Student updatedStudent = studentService.updateStudent(id, student);
      return ResponseEntity.ok(updatedStudent);
    } catch (IllegalArgumentException e) {
      return ResponseEntity.notFound().build();
    }
  }

  @Operation(summary = "Delete student", description = "Remove a student from the system")
  @ApiResponse(responseCode = "204", description = "Student deleted successfully")
  @ApiResponse(responseCode = "404", description = "Student not found")
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
    try {
      studentService.deleteStudent(id);
      return ResponseEntity.noContent().build();
    } catch (IllegalArgumentException e) {
      return ResponseEntity.notFound().build();
    }
  }

  @Operation(summary = "Get student by email", description = "Find a student by their email address")
  @GetMapping("/email/{email}")
  public ResponseEntity<Student> getStudentByEmail(@PathVariable String email) {
    Optional<Student> student = studentService.getStudentByEmail(email);
    if (student.isPresent()) {
      return ResponseEntity.ok(student.get());
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @Operation(summary = "Get students by first name", description = "Find all students with a given first name")
  @GetMapping("/firstname/{firstName}")
  public ResponseEntity<List<Student>> getStudentsByFirstName(@PathVariable String firstName) {
    List<Student> students = studentService.getStudentsByFirstName(firstName);
    return ResponseEntity.ok(students);
  }

  @Operation(summary = "Get students by last name", description = "Find all students with a given last name")
  @GetMapping("/lastname/{lastName}")
  public ResponseEntity<List<Student>> getStudentsByLastName(@PathVariable String lastName) {
    List<Student> students = studentService.getStudentsByLastName(lastName);
    return ResponseEntity.ok(students);
  }
}