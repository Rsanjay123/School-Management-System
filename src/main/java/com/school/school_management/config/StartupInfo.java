package com.school.school_management.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StartupInfo {

  @Value("${server.port:8080}")
  private String serverPort;

  @Value("${server.servlet.context-path:}")
  private String contextPath;

  @PostConstruct
  public void printUrls() {
    String baseUrl = "http://localhost:" + serverPort + contextPath;

    System.out.println("\n" +
        "╔══════════════════════════════════════════════════════════════╗\n" +
        "║           School Management System - API Started!             ║\n" +
        "╠══════════════════════════════════════════════════════════════╣\n" +
        "║  Application URL: " + String.format("%-37s", baseUrl) + "║\n" +
        "║  API Base URL:    " + String.format("%-37s", baseUrl + "/api") + "║\n" +
        "║  Swagger UI:      " + String.format("%-37s", baseUrl + "/swagger-ui/index.html") + "║\n" +
        "║  API Docs (JSON): " + String.format("%-36s", baseUrl + "/v3/api-docs") + "║\n" +
        "╠══════════════════════════════════════════════════════════════╣\n" +
        "║  Student Endpoints:                                         ║\n" +
        "║  • GET    " + String.format("%-48s", baseUrl + "/api/students") + "║\n" +
        "║  • GET    " + String.format("%-48s", baseUrl + "/api/students/{id}") + "║\n" +
        "║  • POST   " + String.format("%-48s", baseUrl + "/api/students") + "║\n" +
        "║  • PUT    " + String.format("%-48s", baseUrl + "/api/students/{id}") + "║\n" +
        "║  • DELETE " + String.format("%-48s", baseUrl + "/api/students/{id}") + "║\n" +
        "║  Teacher Endpoints:                                         ║\n" +
        "║  • GET    " + String.format("%-48s", baseUrl + "/api/teachers") + "║\n" +
        "║  • GET    " + String.format("%-48s", baseUrl + "/api/teachers/{id}") + "║\n" +
        "║  • POST   " + String.format("%-48s", baseUrl + "/api/teachers") + "║\n" +
        "║  • PUT    " + String.format("%-48s", baseUrl + "/api/teachers/{id}") + "║\n" +
        "║  • DELETE " + String.format("%-48s", baseUrl + "/api/teachers/{id}") + "║\n" +
        "╚══════════════════════════════════════════════════════════════╝\n");
  }
}