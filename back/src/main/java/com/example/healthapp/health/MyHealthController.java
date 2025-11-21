package com.example.healthapp.health;

import com.example.healthapp.common.ApiResponse;
import com.example.healthapp.health.dto.DietDto;
import com.example.healthapp.health.dto.ExerciseDto;
import com.example.healthapp.health.dto.HealthDataDto;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/me")
public class MyHealthController {

    private final MyHealthService myHealthService;

    public MyHealthController(MyHealthService myHealthService) {
        this.myHealthService = myHealthService;
    }

    // 1) 로그인한 내 오늘 운동 기록
    @GetMapping("/exercises/today")
    public ApiResponse<List<ExerciseDto>> getMyTodayExercises(Authentication auth) {
        List<ExerciseDto> data = myHealthService.getTodayExercises(auth);
        return ApiResponse.success(data);   // ✅ 이제 에러 안 남
    }

    // 2) 로그인한 내 오늘 식단 기록
    @GetMapping("/diets/today")
    public ApiResponse<List<DietDto>> getMyTodayDiets(Authentication auth) {
        List<DietDto> data = myHealthService.getTodayDiets(auth);
        return ApiResponse.success(data);
    }

    // 3) 로그인한 내 전체 건강 기록(최근 순)
    @GetMapping("/health-data")
    public ApiResponse<List<HealthDataDto>> getMyHealthData(Authentication auth) {
        List<HealthDataDto> data = myHealthService.getAllHealthData(auth);
        return ApiResponse.success(data);
    }
}
