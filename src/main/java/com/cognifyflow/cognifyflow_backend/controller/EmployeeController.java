package com.cognifyflow.cognifyflow_backend.controller;

import com.cognifyflow.cognifyflow_backend.dto.CreateEmployeeRequest;
import com.cognifyflow.cognifyflow_backend.dto.EmployeeResponse;
import com.cognifyflow.cognifyflow_backend.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponse createEmployee(
            @Valid @RequestBody CreateEmployeeRequest request) {

        return employeeService.createEmployee(request);
    }

    @GetMapping
    public List<EmployeeResponse> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{code}")
    public EmployeeResponse getEmployee(@PathVariable String code) {
        return employeeService.getEmployeeByCode(code);
    }
}
