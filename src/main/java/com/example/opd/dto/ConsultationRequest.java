package com.example.opd.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ConsultationRequest(
        @NotBlank(message = "Blood pressure is required") @Size(max = 20, message = "Blood pressure must be at most 20 characters") String bloodPressure,
        @NotNull(message = "Temperature is required") @Digits(integer = 3, fraction = 2, message = "Temperature must have at most 3 integer and 2 decimal digits") BigDecimal temperature,
        @Size(max = 1000, message = "Notes must be at most 1000 characters") String notes) { }
