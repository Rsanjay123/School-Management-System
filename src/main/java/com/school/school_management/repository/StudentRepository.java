package com.school.school_management.repository;

import com.school.school_management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

  Optional<Student> findByEmail(String email);

  List<Student> findByLastName(String lastName);

  List<Student> findByFirstName(String firstName);

  List<Student> findByFirstNameAndLastName(String firstName, String lastName);

  boolean existsByEmail(String email);

  boolean existsById(Long id);

}
