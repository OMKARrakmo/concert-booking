package com.omkar.ticketbooking.entity;

public enum AuditAction {
    BOOKING_ATTEMPT,
    BOOKING_CONFIRMED,
    BOOKING_REJECTED,
    BOOKING_CANCELLED,
    SEAT_LOCK_ATTEMPT,
    SEAT_LOCK_FAILED
}
