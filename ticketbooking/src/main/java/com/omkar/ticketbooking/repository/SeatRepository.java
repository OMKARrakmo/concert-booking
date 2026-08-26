package com.omkar.ticketbooking.repository;

import com.omkar.ticketbooking.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatRepository extends JpaRepository<Seat, Long> {
}
