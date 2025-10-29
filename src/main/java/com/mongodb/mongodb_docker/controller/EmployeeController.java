package com.mongodb.mongodb_docker.controller;

import com.mongodb.mongodb_docker.entity.Employee;
import com.mongodb.mongodb_docker.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeRepository repository;

    @PostMapping("/add-employee")
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee) {
        Employee savedEmployee = repository.save(employee);
        return ResponseEntity.ok(savedEmployee);
    }

    @GetMapping("/get-all-employees")
    public ResponseEntity<List<Employee>> findAllEmployees() {
        List<Employee> employees = repository.findAll();
        return ResponseEntity.ok(employees);
    }

    @DeleteMapping("/delete-employee/{empId}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Integer empId) {
        repository.deleteById(empId);
        return ResponseEntity.ok("Employee deleted successfully");
    }

}
