package com.omkar.ticketbooking.dto;

import com.omkar.ticketbooking.entity.BookingStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BookingResponse(
        Long bookingId,
        Long userId,
        Long seatId,
        BigDecimal amount,
        BookingStatus bookingStatus,
        LocalDateTime createdAt
) {
}
