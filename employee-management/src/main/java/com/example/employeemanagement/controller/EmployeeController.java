package com.example.employeemanagement.controller;

import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeJdbcRepository;
import com.example.employeemanagement.repository.EmployeeJpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeJdbcRepository jdbcRepository;
    private final EmployeeJpaRepository jpaRepository;

    public EmployeeController(EmployeeJdbcRepository jdbcRepository,
                              EmployeeJpaRepository jpaRepository) {
        this.jdbcRepository = jdbcRepository;
        this.jpaRepository = jpaRepository;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return jdbcRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {

        Employee employee = jdbcRepository.findById(id);

        if (employee == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(employee);
    }

    @PostMapping
    public ResponseEntity<String> addEmployee(
            @RequestBody Employee employee) {

        jdbcRepository.save(employee);

        return ResponseEntity.ok("Employee added successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee) {

        int rows = jdbcRepository.update(id, employee);

        if (rows == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Employee updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Long id) {

        int rows = jdbcRepository.delete(id);

        if (rows == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Employee deleted successfully");
    }

    @GetMapping("/department/{department}")
    public List<Employee> getEmployeesByDepartment(@PathVariable String department) {
        return jpaRepository.findByDepartment(department);
    }

    @GetMapping("/name/{name}")
    public List<Employee> getEmployeesByName(@PathVariable String name) {
        return jpaRepository.findByName(name);
    }

    @GetMapping("/salary-greater-than/{salary}")
    public List<Employee> getEmployeesBySalaryGreaterThan(@PathVariable Double salary) {
        return jpaRepository.findBySalaryGreaterThan(salary);
    }
}
