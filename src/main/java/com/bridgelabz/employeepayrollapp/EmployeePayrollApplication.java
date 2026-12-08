/*
 * Starts the employee Spring Boot app.
 * Spring creates the controllers and services at startup.
 */
package com.bridgelabz.employeepayrollapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// Keep the employee logic for this part of the app together.
public class EmployeePayrollApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmployeePayrollApplication.class, args);
    }
}
