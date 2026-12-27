package com.cognifyflow.cognifyflow_backend.dto;

public record EmployeeResponse(
        Long id,
        String employeeCode,
        String name,
        String email,
        String department,
        boolean active
) {}
