package com.school.school_management.service.impl;

import com.school.school_management.dto.teacher.TeacherCreateRequest;
import com.school.school_management.dto.teacher.TeacherResponse;
import com.school.school_management.dto.teacher.TeacherUpdateRequest;
import com.school.school_management.entity.Teacher;
import com.school.school_management.exception.DuplicateResourceException;
import com.school.school_management.exception.ResourceNotFoundException;
import com.school.school_management.mapper.TeacherMapper;
import com.school.school_management.model.AdditionalResponsibilities;
import com.school.school_management.model.Subject;
import com.school.school_management.repository.TeacherRepository;
import com.school.school_management.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class TeacherServiceImpl implements TeacherService {

  @Autowired
  private TeacherRepository teacherRepository;

  @Autowired
  private TeacherMapper teacherMapper;

  @Override
  public List<TeacherResponse> getAllTeachers() {
    return teacherRepository.findAll().stream()
        .map(teacherMapper::toResponse)
        .toList();
  }

  @Override
  public Optional<TeacherResponse> getTeacherById(Long id) {
    return teacherRepository.findById(id).map(teacherMapper::toResponse);
  }

  @Override
  public TeacherResponse createTeacher(TeacherCreateRequest request) {
    Objects.requireNonNull(request, "Teacher details cannot be null.");
    if (teacherRepository.existsByEmail(request.email())) {
      throw new DuplicateResourceException("A teacher with the same email already exists.");
    }
    Teacher teacher = teacherMapper.toEntity(request);
    return teacherMapper.toResponse(teacherRepository.save(teacher));
  }

  @Override
  public TeacherResponse updateTeacher(Long id, TeacherUpdateRequest request) {
    Teacher existingTeacher = teacherRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Teacher with id " + id + " not found."));
    if (teacherRepository.existsByEmail(request.email())
        && !existingTeacher.getEmail().equals(request.email())) {
      throw new DuplicateResourceException("A teacher with the same email already exists.");
    }
    teacherMapper.updateEntity(existingTeacher, request);

    return teacherMapper.toResponse(teacherRepository.save(existingTeacher));
  }

  @Override
  public void deleteTeacher(Long id) {
    Teacher existingTeacher = teacherRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Teacher with id " + id + " not found."));
    teacherRepository.delete(existingTeacher);
  }

  @Override
  public Optional<TeacherResponse> getTeacherByEmail(String email) {
    return teacherRepository.findByEmail(email).map(teacherMapper::toResponse);
  }

  @Override
  public List<TeacherResponse> getTeachersByLastName(String lastName) {
    return teacherRepository.findByLastName(lastName).stream()
        .map(teacherMapper::toResponse)
        .toList();
  }

  @Override
  public List<TeacherResponse> getTeachersByFirstName(String firstName) {
    return teacherRepository.findByFirstName(firstName).stream()
        .map(teacherMapper::toResponse)
        .toList();
  }

  @Override
  public List<TeacherResponse> getTeachersByFirstNameAndLastName(String firstName, String lastName) {
    return teacherRepository.findByFirstNameAndLastName(firstName, lastName).stream()
        .map(teacherMapper::toResponse)
        .toList();
  }

  @Override
  public List<TeacherResponse> getTeachersBySubject(Subject subject) {
    return teacherRepository.findBySubject(subject).stream()
        .map(teacherMapper::toResponse)
        .toList();
  }

  @Override
  public List<TeacherResponse> getTeachersByAdditionalResponsibilities(AdditionalResponsibilities additionalResponsibilities) {
    return teacherRepository.findByAdditionalResponsibilities(additionalResponsibilities).stream()
        .map(teacherMapper::toResponse)
        .toList();
  }

  @Override
  public List<TeacherResponse> getTeachersByYearsOfExperienceGreaterThanEqual(Integer yearsOfExperience) {
    return teacherRepository.findByYearsOfExperienceGreaterThanEqual(yearsOfExperience).stream()
        .map(teacherMapper::toResponse)
        .toList();
  }
}
