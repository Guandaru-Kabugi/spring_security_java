package com.test.demosecurityemployees.service;

import com.test.demosecurityemployees.model.Employee;
import com.test.demosecurityemployees.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService implements EmployeeManagement {
    //we access our repository for the methods
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    //get all employees
    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    //get one employee
    @Override
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    //create a new employee
    @Override
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    //update an employee
    @Override
    public boolean updateEmployee(Employee updatedEmployee) {
        if(employeeRepository.existsById(updatedEmployee.getId())){
            employeeRepository.save(updatedEmployee);
            return true;
        }
        return false;
    }

    //delete an employee
    @Override
    public boolean deleteEmployee(Long id) {
        if(employeeRepository.existsById(id)){
            employeeRepository.deleteById(id);
            return true;
        }
        return false;
    }







}
