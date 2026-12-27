package com.cognifyflow.cognifyflow_backend.controller;

import com.cognifyflow.cognifyflow_backend.dto.CreateSupportRequest;
import com.cognifyflow.cognifyflow_backend.dto.SupportRequestResponse;
import com.cognifyflow.cognifyflow_backend.service.SupportRequestService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class SupportRequestController {

    private final SupportRequestService requestService;

    public SupportRequestController(
            SupportRequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SupportRequestResponse createRequest(
            @Valid @RequestBody CreateSupportRequest request) {

        return requestService.createRequest(request);
    }

    @GetMapping
    public List<SupportRequestResponse> getAllRequests() {
        return requestService.getAllRequests();
    }

    @GetMapping("/{number}")
    public SupportRequestResponse getRequest(
            @PathVariable String number) {

        return requestService.getRequestByNumber(number);
    }

    @GetMapping("/employee/{employeeCode}")
    public List<SupportRequestResponse> getEmployeeRequests(
            @PathVariable String employeeCode) {

        return requestService.getRequestsByEmployee(employeeCode);
    }
}
