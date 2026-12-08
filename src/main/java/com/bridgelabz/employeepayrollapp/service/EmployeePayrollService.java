/*
 * Keeps the employee records used by the API.
 * It handles listing, finding, creating, updating, and deleting.
 */
package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDto;
import com.bridgelabz.employeepayrollapp.exception.EmployeeNotFoundException;
import com.bridgelabz.employeepayrollapp.model.EmployeePayroll;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
// Keep the employee logic for this part of the app together.
public class EmployeePayrollService {
    private final List<EmployeePayroll> employees = new ArrayList<>();
    private long nextId = 1;

    // Return a copy of the saved employee records.
    public synchronized List<EmployeePayroll> list() { return List.copyOf(employees); }

    // Find the employee by ID or report that it is missing.
    public synchronized EmployeePayroll get(long id) {
        return employees.stream().filter(employee -> employee.getId() == id).findFirst()
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    // Assign an ID and save a new employee.
    public synchronized EmployeePayroll create(EmployeePayrollDto request) {
        EmployeePayroll employee = new EmployeePayroll(nextId++, request.getName(), request.getSalary());
        employees.add(employee);
        log.info("Created employee id={}", employee.getId());
        return employee;
    }

    // Change the fields of an existing employee.
    public synchronized EmployeePayroll update(long id, EmployeePayrollDto request) {
        EmployeePayroll employee = get(id);
        employee.setName(request.getName());
        employee.setSalary(request.getSalary());
        log.info("Updated employee id={}", id);
        return employee;
    }

    // Remove an existing employee from the list.
    public synchronized void delete(long id) {
        EmployeePayroll employee = get(id);
        employees.remove(employee);
        log.info("Deleted employee id={}", id);
    }
}
