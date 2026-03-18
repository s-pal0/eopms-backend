package com.example.eopms.service.impl;

import com.example.eopms.dto.request.UserRegistrationRequest;
import com.example.eopms.domain.entity.User;
import com.example.eopms.repository.UserRepository;
import com.example.eopms.service.UserService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User registerUser(UserRegistrationRequest request) {

        User user = new User();
        user.setEmail(request.email());
        user.setPassword(request.password());
        user.setRole(request.role());
        user.setName(request.name());

        return userRepository.save(user);
    }

    @Override
    public User findByUserId(Long userId) {
        return null;
    }
}
