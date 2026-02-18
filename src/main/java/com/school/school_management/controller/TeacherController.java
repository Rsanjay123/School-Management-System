package com.school.school_management.controller;

import com.school.school_management.entity.Teacher;
import com.school.school_management.model.AdditionalResponsibilities;
import com.school.school_management.model.Subject;
import com.school.school_management.service.TeacherService;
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
@RequestMapping("/api/teachers")
@Tag(name = "Teacher Management", description = "APIs for managing teachers")
public class TeacherController {

  @Autowired
  private TeacherService teacherService;

  @Operation(summary = "Get all teachers", description = "Retrieve a list of all teachers")
  @ApiResponse(responseCode = "200", description = "Successfully retrieved list")
  @GetMapping
  public ResponseEntity<List<Teacher>> getAllTeachers() {
    List<Teacher> teachers = teacherService.getAllTeachers();
    return ResponseEntity.ok(teachers);
  }

  @Operation(summary = "Get teacher by ID", description = "Retrieve a teacher by their ID")
  @ApiResponse(responseCode = "200", description = "Teacher found")
  @ApiResponse(responseCode = "404", description = "Teacher not found")
  @GetMapping("/{id}")
  public ResponseEntity<Teacher> getTeacherById(@PathVariable Long id) {
    Optional<Teacher> teacher = teacherService.getTeacherById(id);
    return teacher.map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @Operation(summary = "Create a new teacher", description = "Add a new teacher to the system")
  @ApiResponse(responseCode = "201", description = "Teacher created successfully")
  @ApiResponse(responseCode = "400", description = "Invalid input or duplicate email")
  @PostMapping
  public ResponseEntity<Teacher> createTeacher(@RequestBody @Valid Teacher teacher) {
    try {
      Teacher createdTeacher = teacherService.createTeacher(teacher);
      return ResponseEntity.status(HttpStatus.CREATED).body(createdTeacher);
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest().build();
    }
  }

  @Operation(summary = "Update teacher", description = "Update an existing teacher's information")
  @ApiResponse(responseCode = "200", description = "Teacher updated successfully")
  @ApiResponse(responseCode = "404", description = "Teacher not found")
  @PutMapping("/{id}")
  public ResponseEntity<Teacher> updateTeacher(@PathVariable Long id, @RequestBody @Valid Teacher teacher) {
    try {
      Teacher updatedTeacher = teacherService.updateTeacher(id, teacher);
      return ResponseEntity.ok(updatedTeacher);
    } catch (IllegalArgumentException e) {
      return ResponseEntity.notFound().build();
    }
  }

  @Operation(summary = "Delete teacher", description = "Remove a teacher from the system")
  @ApiResponse(responseCode = "204", description = "Teacher deleted successfully")
  @ApiResponse(responseCode = "404", description = "Teacher not found")
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteTeacher(@PathVariable Long id) {
    try {
      teacherService.deleteTeacher(id);
      return ResponseEntity.noContent().build();
    } catch (IllegalArgumentException e) {
      return ResponseEntity.notFound().build();
    }
  }

  @Operation(summary = "Get teacher by email", description = "Find a teacher by their email address")
  @ApiResponse(responseCode = "200", description = "Teacher found")
  @ApiResponse(responseCode = "404", description = "Teacher not found")
  @GetMapping("/email/{email}")
  public ResponseEntity<Teacher> getTeacherByEmail(@PathVariable String email) {
    Optional<Teacher> teacher = teacherService.getTeacherByEmail(email);
    return teacher.map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @Operation(summary = "Get teachers by first name", description = "Find all teachers with a given first name")
  @GetMapping("/firstname/{firstName}")
  public ResponseEntity<List<Teacher>> getTeachersByFirstName(@PathVariable String firstName) {
    List<Teacher> teachers = teacherService.getTeachersByFirstName(firstName);
    return ResponseEntity.ok(teachers);
  }

  @Operation(summary = "Get teachers by last name", description = "Find all teachers with a given last name")
  @GetMapping("/lastname/{lastName}")
  public ResponseEntity<List<Teacher>> getTeachersByLastName(@PathVariable String lastName) {
    List<Teacher> teachers = teacherService.getTeachersByLastName(lastName);
    return ResponseEntity.ok(teachers);
  }

  @Operation(summary = "Get teachers by subject", description = "Find all teachers who teach a specific subject")
  @GetMapping("/subject/{subject}")
  public ResponseEntity<List<Teacher>> getTeachersBySubject(@PathVariable Subject subject) {
    List<Teacher> teachers = teacherService.getTeachersBySubject(subject);
    return ResponseEntity.ok(teachers);
  }

  @Operation(summary = "Get teachers by additional responsibility", description = "Find all teachers with a specific additional responsibility")
  @GetMapping("/responsibility/{responsibility}")
  public ResponseEntity<List<Teacher>> getTeachersByResponsibility(
      @PathVariable AdditionalResponsibilities responsibility) {
    List<Teacher> teachers = teacherService.getTeachersByAdditionalResponsibilities(responsibility);
    return ResponseEntity.ok(teachers);
  }

  @Operation(summary = "Get teachers by minimum years of experience", description = "Find all teachers with at least the specified years of experience")
  @GetMapping("/experience/{years}")
  public ResponseEntity<List<Teacher>> getTeachersByMinExperience(@PathVariable Integer years) {
    List<Teacher> teachers = teacherService.getTeachersByYearsOfExperienceGreaterThanEqual(years);
    return ResponseEntity.ok(teachers);
  }
}