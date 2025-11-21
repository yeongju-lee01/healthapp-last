package com.example.healthapp.auth;

import com.example.healthapp.auth.dto.*;
import com.example.healthapp.config.JwtTokenProvider;
import com.example.healthapp.user.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtTokenProvider jwt;

    public AuthService(UserRepository repo, PasswordEncoder encoder, JwtTokenProvider jwt) {
        this.repo = repo; this.encoder = encoder; this.jwt = jwt;
    }

    public void signup(SignupRequest req){
        if (repo.existsByEmail(req.email())) throw new IllegalStateException("이미 사용 중인 이메일입니다.");
        User u = User.builder()
                .email(req.email())
                .password(encoder.encode(req.password()))
                .name(req.name())
                .age(req.age())
                .height(req.height())
                .weight(req.weight())
                .role(Role.ROLE_USER)
                .build();
        repo.save(u);
    }

    public String login(LoginRequest req){
        User u = repo.findByEmail(req.email()).orElseThrow(() -> new IllegalStateException("이메일 또는 비밀번호가 올바르지 않습니다."));
        if (!encoder.matches(req.password(), u.getPassword()))
            throw new IllegalStateException("이메일 또는 비밀번호가 올바르지 않습니다.");
        return jwt.generateToken(u.getEmail());
    }
}
