package com.example.healthapp.repository;

import com.example.healthapp.entity.ExerciseEntity;
import com.example.healthapp.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ExerciseRepository extends JpaRepository<ExerciseEntity, Integer> {

    // 특정 유저의 전체 운동 기록
    List<ExerciseEntity> findByUser(User user);

    // 특정 유저의 특정 날짜 운동 기록
    List<ExerciseEntity> findByUserAndExerciseDate(User user, LocalDate date);
}
