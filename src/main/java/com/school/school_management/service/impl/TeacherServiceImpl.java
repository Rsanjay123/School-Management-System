package com.school.school_management.service.impl;

import com.school.school_management.entity.Teacher;
import com.school.school_management.model.AdditionalResponsibilities;
import com.school.school_management.model.Subject;
import com.school.school_management.repository.TeacherRepository;
import com.school.school_management.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class TeacherServiceImpl implements TeacherService {

  @Autowired
  private TeacherRepository teacherRepository;

  @Override
  public List<Teacher> getAllTeachers() {
    return teacherRepository.findAll();
  }

  @Override
  public Optional<Teacher> getTeacherById(Long id) {
    return teacherRepository.findById(id);
  }

  @Override
  public Teacher createTeacher(Teacher teacherDetails) {
    Objects.requireNonNull(teacherDetails, "Teacher details cannot be null.");
    if (teacherRepository.existsByEmail(teacherDetails.getEmail())) {
      throw new IllegalArgumentException("A teacher with the same email already exists.");
    }
    return teacherRepository.save(teacherDetails);
  }

  @Override
  public Teacher updateTeacher(Long id, Teacher teacherDetails) {
    Teacher existingTeacher = teacherRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Teacher with id " + id + " not found."));
    if (teacherRepository.existsByEmail(teacherDetails.getEmail())
        && !existingTeacher.getEmail().equals(teacherDetails.getEmail())) {
      throw new IllegalArgumentException("A teacher with the same email already exists.");
    }
    existingTeacher.setFirstName(teacherDetails.getFirstName());
    existingTeacher.setLastName(teacherDetails.getLastName());
    existingTeacher.setEmail(teacherDetails.getEmail());
    existingTeacher.setDateOfBirth(teacherDetails.getDateOfBirth());
    existingTeacher.setAddress(teacherDetails.getAddress());
    existingTeacher.setPhoneNumber(teacherDetails.getPhoneNumber());
    existingTeacher.setSubject(teacherDetails.getSubject() != null ? teacherDetails.getSubject() : new ArrayList<>());
    existingTeacher.setYearsOfExperience(teacherDetails.getYearsOfExperience());
    existingTeacher.setAdditionalResponsibilities(teacherDetails.getAdditionalResponsibilities());

    return teacherRepository.save(existingTeacher);
  }

  @Override
  public void deleteTeacher(Long id) {
    Teacher existingTeacher = teacherRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Teacher with id " + id + " not found."));
    teacherRepository.delete(existingTeacher);
  }

  @Override
  public Optional<Teacher> getTeacherByEmail(String email) {
    return teacherRepository.findByEmail(email);
  }

  @Override
  public List<Teacher> getTeachersByLastName(String lastName) {
    return teacherRepository.findByLastName(lastName);
  }

  @Override
  public List<Teacher> getTeachersByFirstName(String firstName) {
    return teacherRepository.findByFirstName(firstName);
  }

  @Override
  public List<Teacher> getTeachersByFirstNameAndLastName(String firstName, String lastName) {
    return teacherRepository.findByFirstNameAndLastName(firstName, lastName);
  }

  @Override
  public List<Teacher> getTeachersBySubject(Subject subject) {
    return teacherRepository.findBySubject(subject);
  }

  @Override
  public List<Teacher> getTeachersByAdditionalResponsibilities(AdditionalResponsibilities additionalResponsibilities) {
    return teacherRepository.findByAdditionalResponsibilities(additionalResponsibilities);
  }

  @Override
  public List<Teacher> getTeachersByYearsOfExperienceGreaterThanEqual(Integer yearsOfExperience) {
    return teacherRepository.findByYearsOfExperienceGreaterThanEqual(yearsOfExperience);
  }
}