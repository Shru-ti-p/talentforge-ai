package com.talentforge.auth.controller;

import com.talentforge.auth.dto.LoginRequest;
import com.talentforge.auth.dto.LoginResponse;
import com.talentforge.auth.dto.RegisterRequest;
import com.talentforge.auth.dto.RegisterResponse;
import com.talentforge.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
    @GetMapping("/test")
    public String test() {
        return "JWT Authentication is working!";
    }
    @GetMapping("/founder-test")
    public String founderTest() {
        return "Founder access granted!";
    }
}