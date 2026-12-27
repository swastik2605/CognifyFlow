package com.cognifyflow.cognifyflow_backend.service;

import com.cognifyflow.cognifyflow_backend.dto.CreateSupportRequest;
import com.cognifyflow.cognifyflow_backend.dto.SupportRequestResponse;

import com.cognifyflow.cognifyflow_backend.entity.Employee;
import com.cognifyflow.cognifyflow_backend.entity.RequestStatus;
import com.cognifyflow.cognifyflow_backend.entity.SupportRequest;

import com.cognifyflow.cognifyflow_backend.exception.ResourceNotFoundException;

import com.cognifyflow.cognifyflow_backend.repository.EmployeeRepository;
import com.cognifyflow.cognifyflow_backend.repository.SupportRequestRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SupportRequestService {

    private final EmployeeRepository employeeRepository;
    private final SupportRequestRepository requestRepository;

    public SupportRequestService(
            EmployeeRepository employeeRepository,
            SupportRequestRepository requestRepository) {

        this.employeeRepository = employeeRepository;
        this.requestRepository = requestRepository;
    }

    @Transactional
    public SupportRequestResponse createRequest(
            CreateSupportRequest request) {

        Employee employee = employeeRepository
                .findByEmployeeCode(request.employeeCode())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found: " +
                                        request.employeeCode()
                        )
                );

        if (!employee.isActive()) {
            throw new IllegalArgumentException(
                    "Inactive employees cannot submit requests"
            );
        }

        SupportRequest supportRequest = new SupportRequest();

        supportRequest.setEmployee(employee);
        supportRequest.setCategory(request.category());
        supportRequest.setDescription(request.description());
        supportRequest.setPriority(request.priority());
        supportRequest.setStatus(RequestStatus.OPEN);

        SupportRequest saved =
                requestRepository.save(supportRequest);

        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<SupportRequestResponse> getAllRequests() {

        return requestRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public SupportRequestResponse getRequestByNumber(String number) {

        SupportRequest request = requestRepository
                .findByRequestNumber(number)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Request not found: " + number
                        )
                );

        return toResponse(request);
    }

    @Transactional(readOnly = true)
    public List<SupportRequestResponse> getRequestsByEmployee(
            String employeeCode) {

        if (!employeeRepository.existsByEmployeeCode(employeeCode)) {
            throw new ResourceNotFoundException(
                    "Employee not found: " + employeeCode
            );
        }

        return requestRepository
                .findByEmployeeEmployeeCode(employeeCode)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private SupportRequestResponse toResponse(
            SupportRequest request) {

        return new SupportRequestResponse(
                request.getId(),
                request.getRequestNumber(),
                request.getEmployee().getEmployeeCode(),
                request.getEmployee().getName(),
                request.getCategory(),
                request.getDescription(),
                request.getPriority(),
                request.getStatus(),
                request.getCreatedAt()
        );
    }
}
