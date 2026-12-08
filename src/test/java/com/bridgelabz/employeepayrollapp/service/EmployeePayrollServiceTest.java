/*
 * Checks the employee behavior in this part of the app.
 * The test uses a small example and checks the result.
 */
package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDto;
import com.bridgelabz.employeepayrollapp.exception.EmployeeNotFoundException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeePayrollServiceTest {
    private final EmployeePayrollService service = new EmployeePayrollService();

    @Test
    void createsUpdatesAndDeletesAnEmployee() {
        EmployeePayrollDto request = new EmployeePayrollDto();
        request.setName("Lisa");
        request.setSalary(2000);

        var employee = service.create(request);
        assertEquals(1, employee.getId());
        assertEquals(1, service.list().size());

        // Updating pay should keep the employee's ID.
        request.setSalary(3000);
        assertEquals(3000, service.update(employee.getId(), request).getSalary());
        service.delete(employee.getId());
        assertTrue(service.list().isEmpty());
    }

    @Test
    void missingEmployeeIsReported() {
        assertThrows(EmployeeNotFoundException.class, () -> service.get(99));
    }
}
