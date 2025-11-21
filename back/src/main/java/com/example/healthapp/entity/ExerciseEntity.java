package com.example.healthapp.entity;

import com.example.healthapp.user.User; // 추가
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "exercise")
@Getter
@Setter
public class ExerciseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "exercise_id")
    private Integer exerciseId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;   // 타입을 User로 변경

    @Column(name = "exercise_date", nullable = false)
    private LocalDate exerciseDate;

    @Column(name = "exercise_type", length = 50)
    private String exerciseType;

    @Column(name = "duration")
    private Integer duration;

    @Column(name = "calories_burned")
    private Float caloriesBurned;
}
