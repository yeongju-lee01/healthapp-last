package com.example.healthapp.user;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")        // ✅ DB의 user_id 컬럼과 매핑
    private Integer id;

    @Column(name = "email", nullable = false, length = 120)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    // DB의 username 컬럼을 name 필드에 매핑
    @Column(name = "username", nullable = false, length = 60)
    private String name;

    // 아직 DB에는 없지만, 나중 확장용이라면 일단 nullable 허용해서 컬럼 추가하거나,
    // 당장 필요 없으면 @Transient 로 빼둘 수도 있어.
    @Column(name = "age")
    private Integer age;

    @Column(name = "height")
    private Double height;   // cm

    @Column(name = "weight")
    private Double weight;   // kg

    @Enumerated(EnumType.STRING)
    @Column(name = "role", length = 20)
    private Role role;       // DB에 컬럼 없으면 아래 SQL로 추가

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
