package com.cognifyflow.cognifyflow_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateEmployeeRequest(

        @NotBlank(message = "Employee code is required")
        String employeeCode,

        @NotBlank(message = "Employee name is required")
        String name,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email address")
        String email,

        @NotBlank(message = "Department is required")
        String department

) {}
