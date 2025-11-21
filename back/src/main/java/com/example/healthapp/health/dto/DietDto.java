package com.example.healthapp.health.dto;

import java.time.LocalDate;

public record DietDto(
        Integer id,
        LocalDate date,
        String mealType,    // 아침/점심/저녁/간식
        String foodName,
        Float calories,
        String memo
) {}
