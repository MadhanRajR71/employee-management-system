package com.example.employee_management;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Add employee
    public Employee addEmployee(Employee employee) {
        return repository.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Get employee by ID
    public Employee getEmployeeById(int id) {

    return repository.findById(id)
            .orElseThrow(() -> new EmployeeNotFoundException(id));
}

    // Update employee
   public Employee updateEmployee(int id, Employee updatedEmployee) {

    Employee employee = repository.findById(id)
            .orElseThrow(() -> new EmployeeNotFoundException(id));

    employee.setName(updatedEmployee.getName());
    employee.setDepartment(updatedEmployee.getDepartment());
    employee.setSalary(updatedEmployee.getSalary());

    return repository.save(employee);
}
    // Delete employee
    public void deleteEmployee(int id) {

    Employee employee = repository.findById(id)
            .orElseThrow(() -> new EmployeeNotFoundException(id));

    repository.delete(employee);
}
}
