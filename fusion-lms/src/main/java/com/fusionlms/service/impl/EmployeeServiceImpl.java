package com.fusionlms.service.impl;

import com.fusionlms.dto.EmployeeRequestDTO;
import com.fusionlms.entity.Employee;
import com.fusionlms.entity.Role;
import com.fusionlms.repository.EmployeeRepository;
import com.fusionlms.repository.RoleRepository;
import com.fusionlms.service.EmployeeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final RoleRepository roleRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, RoleRepository roleRepository) {
        this.employeeRepository = employeeRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public Employee createEmployee(EmployeeRequestDTO dto) {
        Role role = roleRepository.findByName(dto.getRoleName()).orElseThrow(() -> new RuntimeException("Role not found"));
        if (employeeRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        Employee e = new Employee(dto.getFullName(), dto.getEmail(), dto.getPassword(), dto.getGender(), dto.getPhone(), dto.getAddress(), dto.getJoindate(), role);
        return employeeRepository.save(e);
    }

    private void ensureAdmin(String adminEmail) {
        Optional<Employee> adminOpt = employeeRepository.findByEmail(adminEmail);
        if (adminOpt.isEmpty() || adminOpt.get().getRole() == null || !"ADMIN".equalsIgnoreCase(adminOpt.get().getRole().getName())) {
            throw new RuntimeException("Action allowed only for ADMIN");
        }
    }

    @Override
    public Employee addFaculty(String adminEmail, EmployeeRequestDTO dto) {
        ensureAdmin(adminEmail);
        dto.setRoleName("FACULTY");
        return createEmployee(dto);
    }

    @Override
    public Employee addStudent(String adminEmail, EmployeeRequestDTO dto) {
        ensureAdmin(adminEmail);
        dto.setRoleName("STUDENT");
        return createEmployee(dto);
    }
}
