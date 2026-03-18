package com.example.eopms.service.impl;

import com.example.eopms.constant.MessageConstants;
import com.example.eopms.domain.entity.User;
import com.example.eopms.dto.request.LoginRequest;
import com.example.eopms.dto.request.UserRegistrationRequest;
import com.example.eopms.dto.response.AuthResponse;
import com.example.eopms.dto.response.UserResponse;
import com.example.eopms.exception.BusinessException;
import com.example.eopms.exception.ResourceNotFountException;
import com.example.eopms.repository.UserRepository;
import com.example.eopms.security.JwtService;
import com.example.eopms.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    //----------------------------------
    // User Registration
    //----------------------------------
    @Override
    public UserResponse register(UserRegistrationRequest request) {

        if(userRepository.findByEmail(request.email().trim()).isPresent()) {
            throw new BusinessException("User with Email " + request.email() + " is already registered");
        }
        User user = new User();
        user.setEmail(request.email().trim());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setName(request.name());
        user.setRole(request.role());

        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser);
    }

    //----------------------------------
    // User Login
    //----------------------------------
    @Override
    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );

        User user = userRepository
                .findByEmail(request.email().trim())
                .orElseThrow(()-> new ResourceNotFountException(MessageConstants.USER_NOT_FOUND));

        String accessToken = jwtService.generateToken(user.getEmail().trim());
//        if(! passwordEncoder.matches(request.password(), user.getPassword())) {
////            Add custom validation
//            throw new BusinessException("Invalid Password");
//        }

//        System.out.println("Password match " + passwordEncoder.matches(request.password(), user.getPassword()));
        return new AuthResponse(accessToken);
    }

    private UserResponse mapToResponse(User user) {
        return new UserResponse(user.getEmail(), user.getName(), user.getRole());
    }
}
