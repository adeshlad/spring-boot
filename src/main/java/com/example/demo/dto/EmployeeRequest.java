package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record EmployeeRequest(

        @NotBlank(message = "Name is required") String name,

        @Email(message = "Invalid email format") String email,

        @NotBlank(message = "Department is required") String department,

        @Positive(message = "Salary must be positive") Double salary) {
}