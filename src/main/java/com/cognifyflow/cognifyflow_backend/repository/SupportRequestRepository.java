package com.cognifyflow.cognifyflow_backend.repository;

import com.cognifyflow.cognifyflow_backend.entity.SupportRequest;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SupportRequestRepository
        extends JpaRepository<SupportRequest, Long> {

    Optional<SupportRequest> findByRequestNumber(String requestNumber);

    List<SupportRequest> findByEmployeeEmployeeCode(
            String employeeCode
    );
}