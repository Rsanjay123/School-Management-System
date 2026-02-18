package com.school.school_management.entity;

import com.school.school_management.model.AdditionalResponsibilities;
import com.school.school_management.model.Subject;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "teacher")
public class Teacher {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "First name is required")
  @Column(name = "first_name", nullable = false)
  private String firstName;

  @NotBlank(message = "Last name is required")
  @Column(name = "last_name", nullable = false)
  private String lastName;

  @NotBlank(message = "Email is required")
  @Email(message = "Email must be valid")
  @Column(name = "email", nullable = false, unique = true)
  private String email;

  @Column(name = "date_of_birth")
  private LocalDate dateOfBirth;

  @Column(name = "phone_number")
  private String phoneNumber;

  @Size(max = 1000)
  @Column(name = "address", length = 1000)
  private String address;

  @ElementCollection(targetClass = Subject.class, fetch = FetchType.EAGER)
  @CollectionTable(name = "teacher_subjects", joinColumns = @JoinColumn(name = "teacher_id"))
  @Enumerated(EnumType.STRING)
  @Column(name = "subject")
  private List<Subject> subject;

  @Min(value = 0, message = "Years of experience cannot be negative")
  @Column(name = "years_of_experience")
  private Integer yearsOfExperience;

  @Enumerated(EnumType.STRING)
  @Column(name = "additional_responsibilities")
  private AdditionalResponsibilities additionalResponsibilities;

  public Teacher() {
  }

  public Teacher(Long id, String firstName, String lastName, String email, LocalDate dateOfBirth,
                 String phoneNumber, String address, List<Subject> subject, Integer yearsOfExperience,
                 AdditionalResponsibilities additionalResponsibilities) {
    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.dateOfBirth = dateOfBirth;
    this.phoneNumber = phoneNumber;
    this.address = address;
    this.subject = subject;
    this.yearsOfExperience = yearsOfExperience;
    this.additionalResponsibilities = additionalResponsibilities;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public LocalDate getDateOfBirth() {
    return dateOfBirth;
  }

  public void setDateOfBirth(LocalDate dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  public String getAddress() {
    return address;
  }

  public void setAddress(String address) {
    this.address = address;
  }

  public List<Subject> getSubject() {
    return subject;
  }

  public void setSubject(List<Subject> subject) {
    this.subject = subject;
  }

  public Integer getYearsOfExperience() {
    return yearsOfExperience;
  }

  public void setYearsOfExperience(Integer yearsOfExperience) {
    this.yearsOfExperience = yearsOfExperience;
  }

  public AdditionalResponsibilities getAdditionalResponsibilities() {
    return additionalResponsibilities;
  }

  public void setAdditionalResponsibilities(AdditionalResponsibilities additionalResponsibilities) {
    this.additionalResponsibilities = additionalResponsibilities;
  }
}
