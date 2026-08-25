package com.omkar.ticketbooking.dto;

import java.time.LocalDateTime;

public record EventCreateResponse(
        Long eventId,
        String name,
        String venue,
        LocalDateTime eventTime,
        int noOfSeats
) {
}
