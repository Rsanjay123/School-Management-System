package com.school.school_management.controller;

import com.school.school_management.dto.teacher.TeacherCreateRequest;
import com.school.school_management.dto.teacher.TeacherResponse;
import com.school.school_management.dto.teacher.TeacherUpdateRequest;
import com.school.school_management.exception.ResourceNotFoundException;
import com.school.school_management.model.AdditionalResponsibilities;
import com.school.school_management.model.Subject;
import com.school.school_management.service.TeacherService;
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
@RequestMapping("/api/teachers")
@Tag(name = "Teacher Management", description = "APIs for managing teachers")
public class TeacherController {

  @Autowired
  private TeacherService teacherService;

  @Operation(summary = "Get all teachers", description = "Retrieve a list of all teachers")
  @ApiResponse(responseCode = "200", description = "Successfully retrieved list")
  @GetMapping
  public ResponseEntity<List<TeacherResponse>> getAllTeachers() {
    List<TeacherResponse> teachers = teacherService.getAllTeachers();
    return ResponseEntity.ok(teachers);
  }

  @Operation(summary = "Get teacher by ID", description = "Retrieve a teacher by their ID")
  @ApiResponse(responseCode = "200", description = "Teacher found")
  @ApiResponse(responseCode = "404", description = "Teacher not found")
  @GetMapping("/{id}")
  public ResponseEntity<TeacherResponse> getTeacherById(@PathVariable Long id) {
    TeacherResponse teacher = teacherService.getTeacherById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Teacher with id " + id + " not found."));
    return ResponseEntity.ok(teacher);
  }

    @PostMapping
    public ResponseEntity<TeacherResponse> createTeacher(@RequestBody @Valid TeacherCreateRequest request) {
        TeacherResponse createdTeacher = teacherService.createTeacher(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTeacher);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeacherResponse> updateTeacher(@PathVariable Long id, @RequestBody @Valid TeacherUpdateRequest request) {
        TeacherResponse updatedTeacher = teacherService.updateTeacher(id, request);
        return ResponseEntity.ok(updatedTeacher);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
        return ResponseEntity.noContent().build();
    }

  @Operation(summary = "Get teacher by email", description = "Find a teacher by their email address")
  @ApiResponse(responseCode = "200", description = "Teacher found")
  @ApiResponse(responseCode = "404", description = "Teacher not found")
  @GetMapping("/email/{email}")
  public ResponseEntity<TeacherResponse> getTeacherByEmail(@PathVariable String email) {
    TeacherResponse teacher = teacherService.getTeacherByEmail(email)
        .orElseThrow(() -> new ResourceNotFoundException("Teacher with email " + email + " not found."));
    return ResponseEntity.ok(teacher);
  }

  @Operation(summary = "Get teachers by first name", description = "Find all teachers with a given first name")
  @GetMapping("/firstname/{firstName}")
  public ResponseEntity<List<TeacherResponse>> getTeachersByFirstName(@PathVariable String firstName) {
    List<TeacherResponse> teachers = teacherService.getTeachersByFirstName(firstName);
    return ResponseEntity.ok(teachers);
  }

  @Operation(summary = "Get teachers by last name", description = "Find all teachers with a given last name")
  @GetMapping("/lastname/{lastName}")
  public ResponseEntity<List<TeacherResponse>> getTeachersByLastName(@PathVariable String lastName) {
    List<TeacherResponse> teachers = teacherService.getTeachersByLastName(lastName);
    return ResponseEntity.ok(teachers);
  }

  @Operation(summary = "Get teachers by subject", description = "Find all teachers who teach a specific subject")
  @GetMapping("/subject/{subject}")
  public ResponseEntity<List<TeacherResponse>> getTeachersBySubject(@PathVariable Subject subject) {
    List<TeacherResponse> teachers = teacherService.getTeachersBySubject(subject);
    return ResponseEntity.ok(teachers);
  }

  @Operation(summary = "Get teachers by additional responsibility", description = "Find all teachers with a specific additional responsibility")
  @GetMapping("/responsibility/{responsibility}")
  public ResponseEntity<List<TeacherResponse>> getTeachersByResponsibility(
      @PathVariable AdditionalResponsibilities responsibility) {
    List<TeacherResponse> teachers = teacherService.getTeachersByAdditionalResponsibilities(responsibility);
    return ResponseEntity.ok(teachers);
  }

  @Operation(summary = "Get teachers by minimum years of experience", description = "Find all teachers with at least the specified years of experience")
  @GetMapping("/experience/{years}")
  public ResponseEntity<List<TeacherResponse>> getTeachersByMinExperience(@PathVariable Integer years) {
    List<TeacherResponse> teachers = teacherService.getTeachersByYearsOfExperienceGreaterThanEqual(years);
    return ResponseEntity.ok(teachers);
  }
}
