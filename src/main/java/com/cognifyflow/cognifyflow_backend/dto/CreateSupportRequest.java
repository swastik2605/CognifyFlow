package com.cognifyflow.cognifyflow_backend.dto;


import com.cognifyflow.cognifyflow_backend.entity.RequestCategory;
import com.cognifyflow.cognifyflow_backend.entity.RequestPriority;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateSupportRequest(

        @NotBlank(message = "Employee code is required")
        String employeeCode,

        @NotNull(message = "Category is required")
        RequestCategory category,

        @NotBlank(message = "Description is required")
        @Size(max = 2000,
                message = "Description cannot exceed 2000 characters")
        String description,

        @NotNull(message = "Priority is required")
        RequestPriority priority

) {}