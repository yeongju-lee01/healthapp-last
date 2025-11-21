package com.example.healthapp.ai;

import lombok.Data;

import java.util.List;

@Data
public class AiRecommendResponse {

    private String traceId;      // trace_id
    private String exercise;     // 운동 요약 문자열
    private String diet;         // 식단 요약 문자열

    private DietDetail dietDetail;      // diet_detail 전체
    private String lifestyle;           // 생활 습관 설명
    private String walking;             // 걷기 권장 설명

    private List<WorkoutDay> workout;   // 요일별 운동 루틴 리스트

    @Data
    public static class DietDetail {
        private String breakfast;
        private String lunch;
        private String dinner;
        private String snack;
        private Integer total_kcal;  // JSON 키가 total_kcal라서 그대로 맞춤
    }

    @Data
    public static class WorkoutDay {
        private String day;       // "월", "화" ...
        private String warmup;    // 워밍업 설명
        private List<WorkoutMain> main;
        private String cooldown;  // 마무리 스트레칭
    }

    @Data
    public static class WorkoutMain {
        private String exercise;  // 운동 이름
        private Integer sets;     // 세트 수
        private String reps;      // "8~12" 같은 문자열
        private String rest;      // 휴식 정보 (예: "60~90s")
        private String time;      // 시간 기반 운동일 경우
        private Double weight;    // 무게(kg)가 있는 경우
    }

}
