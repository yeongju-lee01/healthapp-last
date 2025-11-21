package com.example.healthapp.entity;

import com.example.healthapp.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "diet")
@Getter
@Setter
public class DietEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "diet_id")
    private Integer dietId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;   // User로 변경

    @Column(name = "meal_date", nullable = false)
    private LocalDate mealDate;

    @Column(name = "meal_type", nullable = false, length = 10)
    private String mealType;

    @Column(name = "food_name", length = 100)
    private String foodName;

    @Column(name = "calories")
    private Float calories;

    @Column(name = "memo", columnDefinition = "TEXT")
    private String memo;
}
