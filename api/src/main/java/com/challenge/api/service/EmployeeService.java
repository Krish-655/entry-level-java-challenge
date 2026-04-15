package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import com.challenge.api.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        return repository.findById(uuid).orElseThrow(RuntimeException::new);
    }

    public Employee createEmployee(EmployeeImpl employee) {
    employee.setUuid(UUID.randomUUID());
    return repository.save(employee);
    }
}