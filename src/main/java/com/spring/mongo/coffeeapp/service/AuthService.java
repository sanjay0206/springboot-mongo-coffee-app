package com.spring.mongo.coffeeapp.service;


import com.spring.mongo.coffeeapp.dto.request.LoginRequest;
import com.spring.mongo.coffeeapp.dto.request.RegisterRequest;
import com.spring.mongo.coffeeapp.dto.response.UserResponse;
import com.spring.mongo.coffeeapp.model.User;
import com.spring.mongo.coffeeapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    @Autowired
    private final UserRepository userRepository;

    public UserResponse authenticateUser(LoginRequest loginRequest) {
        Optional<User> optionalUser = userRepository.findByEmail(loginRequest.getEmail());

        if (optionalUser.isEmpty()) {
            throw new IllegalStateException("Email not found!");
        }

        User user = optionalUser.get();
        if (!loginRequest.getPassword().equals(user.getPassword())) {
            throw new IllegalStateException("Invalid password!");
        }

        return mapToDTO(user);
    }

    public UserResponse registerUser(RegisterRequest registerRequest) {
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new IllegalStateException("Email is already in use!");
        }

        User user = mapToEntity(registerRequest);
        User savedUser = userRepository.save(user);
        return mapToDTO(savedUser);
    }

    private User mapToEntity(RegisterRequest request) {
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setCreatedAt(LocalDate.now());
        return user;
    }

    private UserResponse mapToDTO(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setCreatedAt(user.getCreatedAt());
        return response;
    }
}
