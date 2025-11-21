package com.example.healthapp.health.dto;

import java.time.LocalDate;

public record HealthDataDto(
        Integer id,
        LocalDate date,
        Float weight,
        String bloodPressure,
        Integer heartRate
) {}
