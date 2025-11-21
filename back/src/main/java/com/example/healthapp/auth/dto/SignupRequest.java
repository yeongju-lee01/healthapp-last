package com.example.healthapp.auth.dto;

import jakarta.validation.constraints.*;

public record SignupRequest(
        @Email @NotBlank String email,
        @NotBlank @Size(min=8, max=64) String password,
        @NotBlank String name,
        @Min(0) Integer age,
        @PositiveOrZero Double height,
        @PositiveOrZero Double weight
) {}
