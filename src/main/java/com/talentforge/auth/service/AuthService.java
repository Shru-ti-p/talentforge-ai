package com.talentforge.auth.service;

import com.talentforge.auth.dto.LoginRequest;
import com.talentforge.auth.dto.LoginResponse;
import com.talentforge.auth.dto.RegisterRequest;
import com.talentforge.auth.dto.RegisterResponse;

public interface AuthService {

    // Register a new user
    RegisterResponse register(RegisterRequest request);

    // Login existing user
    LoginResponse login(LoginRequest request);
}