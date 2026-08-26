package com.omkar.ticketbooking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record BookingRequest(
        @NotNull(message = "Event id is required")
        Long eventId,

        @NotNull(message = "Seat id is required")
        Long seatId,

        @NotNull(message = "Amount is required")
        @Positive(message = "Amount must be greater than zero")
        BigDecimal amount
) {
}
