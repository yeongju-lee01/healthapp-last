package com.example.healthapp.user;

import com.example.healthapp.user.dto.UpdateProfileRequest;
import com.example.healthapp.user.dto.UserProfileDto;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo){ this.repo = repo; }

    public User me(Authentication auth){
        String email = auth.getName();
        return repo.findByEmail(email).orElseThrow();
    }

    public UserProfileDto toDto(User u){
        return new UserProfileDto(
                u.getId(), u.getEmail(), u.getName(),
                u.getAge(), u.getHeight(), u.getWeight(),
                u.getRole().name()
        );
    }

    @Transactional
    public UserProfileDto updateMe(Authentication auth, UpdateProfileRequest req){
        User u = me(auth);
        if (req.name() != null)   u.setName(req.name());
        if (req.age() != null)    u.setAge(req.age());
        if (req.height() != null) u.setHeight(req.height());
        if (req.weight() != null) u.setWeight(req.weight());
        return toDto(u); // JPA dirty checking으로 자동 반영
    }
}
