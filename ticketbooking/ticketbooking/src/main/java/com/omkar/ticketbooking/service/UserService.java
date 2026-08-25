package com.omkar.ticketbooking.service;

import com.omkar.ticketbooking.dto.SignupRequest;
import com.omkar.ticketbooking.dto.SignupResponse;
import com.omkar.ticketbooking.entity.User;
import com.omkar.ticketbooking.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public SignupResponse signup(SignupRequest request) {
        Optional<User> existingUser = userRepository.findByEmail(request.email());
        if (existingUser.isPresent()) {
            throw new IllegalArgumentException("Email is already in use");
        }

        User user = new User();
        user.setEmail(request.email());
        user.setPassword(request.password());
        user.setRole(request.role());

        User savedUser = userRepository.save(user);

        return new SignupResponse(savedUser.getId(), savedUser.getEmail(), savedUser.getRole());
    }
}
