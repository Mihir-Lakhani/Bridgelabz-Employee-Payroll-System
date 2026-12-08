/*
 * Reports when a requested employee ID does not exist.
 * The exception handler turns it into a 404 response.
 */
package com.bridgelabz.employeepayrollapp.exception;

// Keep the employee logic for this part of the app together.
public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(long id) { super("Employee not found: " + id); }
}
