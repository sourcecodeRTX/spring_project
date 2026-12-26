package com.example.employeemanagement.repository;

import com.example.employeemanagement.model.Employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Employee> findAll() {

        String sql = "SELECT * FROM employees";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            Employee employee = new Employee();

            employee.setId(rs.getLong("id"));
            employee.setName(rs.getString("name"));
            employee.setEmail(rs.getString("email"));
            employee.setDepartment(rs.getString("department"));
            employee.setSalary(rs.getDouble("salary"));

            return employee;
        });
    }

    public Employee findById(Long id) {

        String sql = "SELECT * FROM employees WHERE id = ?";

        List<Employee> employees = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {

                    Employee employee = new Employee();

                    employee.setId(rs.getLong("id"));
                    employee.setName(rs.getString("name"));
                    employee.setEmail(rs.getString("email"));
                    employee.setDepartment(rs.getString("department"));
                    employee.setSalary(rs.getDouble("salary"));

                    return employee;
                },
                id
        );

        if (employees.isEmpty()) {
            return null;
        }

        return employees.get(0);
    }

    public int save(Employee employee) {

        String sql = """
                INSERT INTO employees
                (name, email, department, salary)
                VALUES (?, ?, ?, ?)
                """;

        return jdbcTemplate.update(
                sql,
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getSalary()
        );
    }

    public int update(Long id, Employee employee) {

        String sql = """
                UPDATE employees
                SET name = ?, email = ?, department = ?, salary = ?
                WHERE id = ?
                """;

        return jdbcTemplate.update(
                sql,
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getSalary(),
                id
        );
    }

    public int delete(Long id) {

        String sql = "DELETE FROM employees WHERE id = ?";

        return jdbcTemplate.update(sql, id);
    }
}