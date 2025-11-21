package com.example.healthapp.auth;

import com.example.healthapp.auth.dto.*;
import com.example.healthapp.common.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/signup")
    public ApiResponse<String> signup(@RequestBody @Valid SignupRequest req){
        service.signup(req);
        return ApiResponse.success("회원가입 완료");
    }

    @PostMapping("/login")
    public ApiResponse<TokenResponse> login(@RequestBody @Valid LoginRequest req){
        String token = service.login(req);
        return ApiResponse.success(new TokenResponse(token));
    }
}
