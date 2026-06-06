package com.ciphermind.ciphermind.controller;

import com.ciphermind.ciphermind.dto.RegisterRequest;
import com.ciphermind.ciphermind.entity.User;
import com.ciphermind.ciphermind.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ciphermind.ciphermind.dto.LoginRequest;
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {

        authService.register(request);

        return "User Registered Successfully";
    }
    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest request) {

        return authService.login(request);
}
}