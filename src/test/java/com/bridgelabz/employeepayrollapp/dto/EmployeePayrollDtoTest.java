/*
 * Checks the employee behavior in this part of the app.
 * The test uses a small example and checks the result.
 */
package com.bridgelabz.employeepayrollapp.dto;

import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeePayrollDtoTest {
    @Test
    void salaryMustBeAtLeastFiveHundred() {
        try (var factory = Validation.buildDefaultValidatorFactory()) {
            EmployeePayrollDto request = new EmployeePayrollDto();
            request.setName("Lisa");
            request.setSalary(300);

            // The minimum salary rule should reject the request.
            assertFalse(factory.getValidator().validate(request).isEmpty());
            request.setSalary(500);
            assertTrue(factory.getValidator().validate(request).isEmpty());
        }
    }
}
