package com.example.eopms.service;

import com.example.eopms.dto.request.UserRegistrationRequest;
import com.example.eopms.domain.entity.User;

public interface UserService {

    User registerUser(UserRegistrationRequest request);

    User findByUserId(Long userId);
}
