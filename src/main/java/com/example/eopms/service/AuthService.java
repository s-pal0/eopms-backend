package com.example.eopms.service;

import com.example.eopms.dto.request.LoginRequest;
import com.example.eopms.dto.request.UserRegistrationRequest;
import com.example.eopms.dto.response.AuthResponse;
import com.example.eopms.dto.response.UserResponse;

public interface AuthService {

    UserResponse register(UserRegistrationRequest request);
    AuthResponse login(LoginRequest request);
}
