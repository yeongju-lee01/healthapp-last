package com.example.healthapp.user;

import com.example.healthapp.common.ApiResponse;
import com.example.healthapp.user.dto.UpdateProfileRequest;
import com.example.healthapp.user.dto.UserProfileDto;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service){ this.service = service; }

    @GetMapping("/me")
    public ApiResponse<UserProfileDto> me(Authentication auth){
        return ApiResponse.success(service.toDto(service.me(auth)));
    }

    @PutMapping("/me")
    public ApiResponse<UserProfileDto> updateMe(Authentication auth,
                                                @RequestBody @Valid UpdateProfileRequest req){
        return ApiResponse.success(service.updateMe(auth, req));
    }
}
