package com.example.employee_management;

//package com.example.employee_management;

public class EmployeeNotFoundException extends RuntimeException {

    public EmployeeNotFoundException(int id) {
        super("Employee not found with ID: " + id);
    }
}
