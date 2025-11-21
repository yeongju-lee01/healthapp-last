package com.example.healthapp.repository;

import com.example.healthapp.entity.DietEntity;
import com.example.healthapp.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface DietRepository extends JpaRepository<DietEntity, Integer> {

    List<DietEntity> findByUser(User user);

    List<DietEntity> findByUserAndMealDate(User user, LocalDate date);
}
