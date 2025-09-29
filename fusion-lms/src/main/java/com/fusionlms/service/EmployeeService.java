package com.fusionlms.service;

import com.fusionlms.dto.EmployeeRequestDTO;
import com.fusionlms.entity.Employee;

public interface EmployeeService {
    Employee createEmployee(EmployeeRequestDTO dto);
    Employee addFaculty(String adminEmail, EmployeeRequestDTO dto);
    Employee addStudent(String adminEmail, EmployeeRequestDTO dto);
    
    
}
