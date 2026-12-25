package com.example.employee_management;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // ADD
    @PostMapping
    public Employee addEmployee(@Valid @RequestBody Employee employee) {
        return service.addEmployee(employee);
    }

    // GET ALL
    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    // GET BY ID
@GetMapping("/{id}")
public Employee getEmployeeById(@PathVariable int id) {
    return service.getEmployeeById(id);
}

// UPDATE
@PutMapping("/{id}")
public Employee updateEmployee(
        @PathVariable int id,
        @Valid @RequestBody Employee updatedEmployee) {

    return service.updateEmployee(id, updatedEmployee);
}

// DELETE
@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteEmployee(@PathVariable int id) {

    service.deleteEmployee(id);

    return ResponseEntity.noContent().build();
}
}