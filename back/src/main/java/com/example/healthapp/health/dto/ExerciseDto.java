package com.example.healthapp.health.dto;

import java.time.LocalDate;

public record ExerciseDto(
        Integer id,
        LocalDate date,
        String type,
        Integer duration,       // 분
        Float caloriesBurned
) {}
