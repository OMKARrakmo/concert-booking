package com.omkar.ticketbooking.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record EventCreateRequest(
        @NotBlank(message = "Name is required")
        String name,

        @NotBlank(message = "Venue is required")
        String venue,

        @NotNull(message = "Event time is required")
        LocalDateTime eventTime,

        @Min(value = 1, message = "Number of seats must be at least 1")
        int noOfSeats
) {
}
