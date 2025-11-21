package com.example.healthapp.health;

import com.example.healthapp.entity.DietEntity;
import com.example.healthapp.entity.ExerciseEntity;
import com.example.healthapp.entity.HealthDataEntity;
import com.example.healthapp.health.dto.DietDto;
import com.example.healthapp.health.dto.ExerciseDto;
import com.example.healthapp.health.dto.HealthDataDto;
import com.example.healthapp.repository.DietRepository;
import com.example.healthapp.repository.ExerciseRepository;
import com.example.healthapp.repository.HealthDataRepository;
import com.example.healthapp.user.User;
import com.example.healthapp.user.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MyHealthService {

    private final UserRepository userRepository;
    private final ExerciseRepository exerciseRepository;
    private final DietRepository dietRepository;
    private final HealthDataRepository healthDataRepository;

    public MyHealthService(UserRepository userRepository,
                           ExerciseRepository exerciseRepository,
                           DietRepository dietRepository,
                           HealthDataRepository healthDataRepository) {
        this.userRepository = userRepository;
        this.exerciseRepository = exerciseRepository;
        this.dietRepository = dietRepository;
        this.healthDataRepository = healthDataRepository;
    }

    // 공통: 현재 로그인 유저 가져오기
    private User getCurrentUser(Authentication auth) {
        String email = auth.getName(); // JWT에서 넣어준 username = email
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("사용자를 찾을 수 없습니다."));
    }

    // 1) 내 오늘 운동 기록
    public List<ExerciseDto> getTodayExercises(Authentication auth) {
        User user = getCurrentUser(auth);
        LocalDate today = LocalDate.now();

        List<ExerciseEntity> entities =
                exerciseRepository.findByUserAndExerciseDate(user, today);

        return entities.stream()
                .map(e -> new ExerciseDto(
                        e.getExerciseId(),
                        e.getExerciseDate(),
                        e.getExerciseType(),
                        e.getDuration(),
                        e.getCaloriesBurned()
                ))
                .toList();
    }

    // 2) 내 오늘 식단 기록
    public List<DietDto> getTodayDiets(Authentication auth) {
        User user = getCurrentUser(auth);
        LocalDate today = LocalDate.now();

        List<DietEntity> entities =
                dietRepository.findByUserAndMealDate(user, today);

        return entities.stream()
                .map(d -> new DietDto(
                        d.getDietId(),
                        d.getMealDate(),
                        d.getMealType(),
                        d.getFoodName(),
                        d.getCalories(),
                        d.getMemo()
                ))
                .toList();
    }

    // 3) 내 전체 건강 데이터(최근 순)
    public List<HealthDataDto> getAllHealthData(Authentication auth) {
        User user = getCurrentUser(auth);

        List<HealthDataEntity> entities =
                healthDataRepository.findByUserOrderByRecordDateDesc(user);

        return entities.stream()
                .map(h -> new HealthDataDto(
                        h.getHealthId(),
                        h.getRecordDate(),
                        h.getWeight(),
                        h.getBloodPressure(),
                        h.getHeartRate()
                ))
                .toList();
    }
}
