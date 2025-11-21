package com.example.healthapp.user.dto;

import jakarta.validation.constraints.*;

public record UpdateProfileRequest(
        @Size(min = 1, max = 60) String name,
        @Min(0) Integer age,
        @PositiveOrZero Double height,   // cm
        @PositiveOrZero Double weight    // kg
) {}
