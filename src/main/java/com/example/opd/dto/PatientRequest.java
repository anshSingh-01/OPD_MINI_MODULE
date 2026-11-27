package com.example.opd.dto;

import com.example.opd.entity.Gender;
import jakarta.validation.constraints.*;

public record PatientRequest(
        @NotBlank(message = "Name is required") @Size(max = 100, message = "Name must be at most 100 characters") String name,
        @NotNull(message = "Gender is required") Gender gender,
        @NotNull(message = "Age is required") @Min(value = 0, message = "Age must be between 0 and 120") @Max(value = 120, message = "Age must be between 0 and 120") Integer age,
        @NotBlank(message = "Phone is required") @Pattern(regexp = "\\d{10}", message = "Phone must contain exactly 10 digits") String phone) { }
