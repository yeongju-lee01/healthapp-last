package com.example.healthapp.user.dto;

public record UserProfileDto(
        Integer id,
        String email,
        String name,
        Integer age,
        Double height,
        Double weight,
        String role
) {}
