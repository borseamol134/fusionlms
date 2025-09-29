package com.fusionlms.controller;

import com.fusionlms.dto.EmployeeRequestDTO;
import com.fusionlms.entity.Employee;
import com.fusionlms.service.EmployeeService;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(@Validated @RequestBody EmployeeRequestDTO dto) {
        Employee e = employeeService.createEmployee(dto);
        return ResponseEntity.ok(e);
    }

    @PostMapping("/add-faculty")
    public ResponseEntity<?> addFaculty(@RequestHeader("adminEmail") String adminEmail, @Validated @RequestBody EmployeeRequestDTO dto) {
        Employee e = employeeService.addFaculty(adminEmail, dto);
        return ResponseEntity.ok(e);
    }

    @PostMapping("/add-student")
    public ResponseEntity<?> addStudent(@RequestHeader("adminEmail") String adminEmail, @Validated @RequestBody EmployeeRequestDTO dto) {
        Employee e = employeeService.addStudent(adminEmail, dto);
        return ResponseEntity.ok(e);
    }
    
   }
