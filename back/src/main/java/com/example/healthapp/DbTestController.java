package com.example.healthapp;

import com.example.healthapp.user.User;
import com.example.healthapp.user.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DbTestController {

    private final UserRepository userRepository;

    public DbTestController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/api/test/users")
    public List<User> getUsers() {
        return userRepository.findAll();
    }
}
