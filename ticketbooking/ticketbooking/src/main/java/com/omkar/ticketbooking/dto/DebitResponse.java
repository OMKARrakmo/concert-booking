package com.omkar.ticketbooking.dto;

public record DebitResponse(
        boolean success,
        String message
) {
}
