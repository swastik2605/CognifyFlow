package com.cognifyflow.cognifyflow_backend.dto;


import com.cognifyflow.cognifyflow_backend.entity.RequestCategory;
import com.cognifyflow.cognifyflow_backend.entity.RequestPriority;
import com.cognifyflow.cognifyflow_backend.entity.RequestStatus;

import java.time.LocalDateTime;

public record SupportRequestResponse(
        Long id,
        String requestNumber,
        String employeeCode,
        String employeeName,
        RequestCategory category,
        String description,
        RequestPriority priority,
        RequestStatus status,
        LocalDateTime createdAt
) {}