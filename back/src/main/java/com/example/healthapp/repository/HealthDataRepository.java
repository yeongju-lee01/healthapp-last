package com.example.healthapp.repository;

import com.example.healthapp.entity.HealthDataEntity;
import com.example.healthapp.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface HealthDataRepository extends JpaRepository<HealthDataEntity, Integer> {

    List<HealthDataEntity> findByUser(User user);

    // 날짜 기준으로 정렬해서 전체 기록 보기
    List<HealthDataEntity> findByUserOrderByRecordDateDesc(User user);

    // 특정 날짜 기록만 보기
    List<HealthDataEntity> findByUserAndRecordDate(User user, LocalDate date);
}
