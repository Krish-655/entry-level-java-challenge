package com.challenge.api.repository;

import com.challenge.api.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class EmployeeRepository {

    private final Map<UUID, Employee> store = new HashMap<>();

    public List<Employee> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Employee> findById(UUID uuid) {
        return Optional.ofNullable(store.get(uuid));
    }

    public Employee save(Employee employee) {
        store.put(employee.getUuid(), employee);
        return employee;
    }
}