package com.cognifyflow.cognifyflow_backend.service;

import com.cognifyflow.cognifyflow_backend.dto.CreateEmployeeRequest;
import com.cognifyflow.cognifyflow_backend.dto.EmployeeResponse;
import com.cognifyflow.cognifyflow_backend.entity.Employee;
import com.cognifyflow.cognifyflow_backend.exception.DuplicateResourceException;
import com.cognifyflow.cognifyflow_backend.exception.ResourceNotFoundException;
import com.cognifyflow.cognifyflow_backend.repository.EmployeeRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Transactional
    public EmployeeResponse createEmployee(CreateEmployeeRequest request) {

        if (employeeRepository.existsByEmployeeCode(request.employeeCode())) {
            throw new DuplicateResourceException(
                    "Employee code already exists"
            );
        }

        if (employeeRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException(
                    "Email already exists"
            );
        }

        Employee employee = new Employee();

        employee.setEmployeeCode(request.employeeCode());
        employee.setName(request.name());
        employee.setEmail(request.email());
        employee.setDepartment(request.department());

        Employee saved = employeeRepository.save(employee);

        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<EmployeeResponse> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeByCode(String code) {

        Employee employee = employeeRepository
                .findByEmployeeCode(code)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found: " + code
                        )
                );

        return toResponse(employee);
    }

    private EmployeeResponse toResponse(Employee employee) {

        return new EmployeeResponse(
                employee.getId(),
                employee.getEmployeeCode(),
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.isActive()
        );
    }
}