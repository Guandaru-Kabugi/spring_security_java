package com.test.demosecurityemployees.service;

import com.test.demosecurityemployees.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeManagement {
    List<Employee> getAllEmployees();
    Optional<Employee> getEmployeeById(Long id);
    Employee addEmployee(Employee employee);
    boolean updateEmployee(Employee updatedEmployee);
    boolean deleteEmployee(Long id);
}

