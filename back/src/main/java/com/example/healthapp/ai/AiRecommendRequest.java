package com.example.healthapp.ai;

import lombok.Data;

@Data
public class AiRecommendRequest {

    private int age;        // 나이
    private String gender;  // "M" 또는 "F"
    private int height;     // 키 (cm)
    private int weight;     // 몸무게 (kg)
    private String goal;    // "감량" / "유지" / "벌크업"

    // 선택값 (Flask에서 기본값 3일, 45분이라서 없어도 되지만 포함해두는 게 좋음)
    private int days;       // 주당 운동일수
    private int minutes;    // 1회 운동시간

}
