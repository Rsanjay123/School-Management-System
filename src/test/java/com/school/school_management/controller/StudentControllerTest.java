package com.school.school_management.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.school.school_management.dto.student.StudentCreateRequest;
import com.school.school_management.exception.DuplicateResourceException;
import com.school.school_management.exception.GlobalExceptionHandler;
import com.school.school_management.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

  @Mock
  private StudentService studentService;

  private MockMvc mockMvc;
  private ObjectMapper objectMapper;

  @BeforeEach
  void setUp() {
    StudentController controller = new StudentController();
    ReflectionTestUtils.setField(controller, "studentService", studentService);

    LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
    validator.afterPropertiesSet();

    mockMvc = MockMvcBuilders.standaloneSetup(controller)
        .setControllerAdvice(new GlobalExceptionHandler())
        .setValidator(validator)
        .build();
    objectMapper = new ObjectMapper();
  }

  @Test
  void getStudentById_whenMissing_returnsApiError404() throws Exception {
    given(studentService.getStudentById(999L)).willReturn(Optional.empty());

    mockMvc.perform(get("/api/students/999"))
        .andExpect(status().isNotFound())
        .andExpect(jsonPath("$.code").value("RESOURCE_NOT_FOUND"));
  }

  @Test
  void createStudent_whenDuplicate_returnsApiError409() throws Exception {
    StudentCreateRequest request = new StudentCreateRequest(
        "Aarav",
        "Sharma",
        "aarav.sharma@example.com",
        null,
        null,
        null
    );
    given(studentService.createStudent(any(StudentCreateRequest.class)))
        .willThrow(new DuplicateResourceException("Duplicate email"));

    mockMvc.perform(post("/api/students")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isConflict())
        .andExpect(jsonPath("$.code").value("DUPLICATE_RESOURCE"));
  }

  @Test
  void createStudent_whenInvalidPayload_returnsApiError400() throws Exception {
    String invalidJson = "{\"lastName\":\"Sharma\",\"email\":\"not-an-email\"}";

    mockMvc.perform(post("/api/students")
            .contentType(MediaType.APPLICATION_JSON)
            .content(invalidJson))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"));
  }
}
