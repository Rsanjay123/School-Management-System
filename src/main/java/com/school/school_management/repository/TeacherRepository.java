package com.school.school_management.repository;

import com.school.school_management.entity.Teacher;
import com.school.school_management.model.AdditionalResponsibilities;
import com.school.school_management.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

  Optional<Teacher> findByEmail(String email);

  List<Teacher> findByLastName(String lastName);

  List<Teacher> findByFirstName(String firstName);

  List<Teacher> findByFirstNameAndLastName(String firstName, String lastName);

  boolean existsByEmail(String email);

  boolean existsById(Long id);

  List<Teacher> findByAdditionalResponsibilities(AdditionalResponsibilities additionalResponsibilities);

  List<Teacher> findByYearsOfExperienceGreaterThanEqual(Integer yearsOfExperience);

  @Query("SELECT t FROM Teacher t JOIN t.subject s WHERE s = :subject")
  List<Teacher> findBySubject(@Param("subject") Subject subject);

  @Query("SELECT t FROM Teacher t JOIN t.subject s WHERE s IN :subjects")
  List<Teacher> findBySubjectIn(@Param("subjects") List<Subject> subjects);
}
