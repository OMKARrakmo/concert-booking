package com.omkar.ticketbooking.service;

import com.omkar.ticketbooking.dto.SignupRequest;
import com.omkar.ticketbooking.dto.SignupResponse;
import com.omkar.ticketbooking.entity.User;
import com.omkar.ticketbooking.entity.Wallet;
import com.omkar.ticketbooking.repository.UserRepository;
import com.omkar.ticketbooking.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;


    public SignupResponse signup(SignupRequest request) {
        Optional<User> existingUser = userRepository.findByEmail(request.email());
        if (existingUser.isPresent()) {
            throw new IllegalArgumentException("Email is already in use");
        }

        Wallet wallet = new Wallet();

        User user = new User();
        user.setEmail(request.email());
        user.setPassword(request.password());
        user.setRole(request.role());

        User savedUser = userRepository.save(user);
        wallet.setUser(user);
        walletRepository.save(wallet);


        return new SignupResponse(savedUser.getId(), savedUser.getEmail(), savedUser.getRole());
    }
}
