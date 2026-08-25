package com.omkar.ticketbooking.dto;

import com.omkar.ticketbooking.entity.Role;

public record SignupResponse(
        Long id,
        String email,
        Role role
) {
}
