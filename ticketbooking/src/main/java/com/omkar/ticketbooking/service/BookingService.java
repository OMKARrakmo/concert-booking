package com.omkar.ticketbooking.service;

import com.omkar.ticketbooking.dto.BookingRequest;
import com.omkar.ticketbooking.dto.BookingResponse;
import com.omkar.ticketbooking.dto.DebitRequest;
import com.omkar.ticketbooking.dto.DebitResponse;
import com.omkar.ticketbooking.entity.Booking;
import com.omkar.ticketbooking.entity.BookingStatus;
import com.omkar.ticketbooking.entity.Event;
import com.omkar.ticketbooking.entity.Seat;
import com.omkar.ticketbooking.entity.SeatStatus;
import com.omkar.ticketbooking.entity.User;
import com.omkar.ticketbooking.exception.ResourceNotFoundException;
import com.omkar.ticketbooking.repository.BookingRepository;
import com.omkar.ticketbooking.repository.SeatRepository;
import com.omkar.ticketbooking.repository.UserRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final SeatRepository seatRepository;
    private final WalletService walletService;

    public BookingResponse createBooking(final Long userId, final BookingRequest request) {
        Seat seat = seatRepository.findById(request.seatId())
                .orElseThrow(() -> new ResourceNotFoundException("Seat", request.seatId()));

        Event event = seat.getEvent();
        if (event == null || !event.getId().equals(request.eventId())) {
            throw new ResourceNotFoundException("Event", request.eventId());
        }

        if (seat.getStatus() != SeatStatus.AVAILABLE) {
            throw new ResourceNotFoundException("Seat", request.seatId());
        }

        seat.setStatus(SeatStatus.BLOCKED);
        seatRepository.save(seat);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", userId));

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setSeat(seat);
        booking.setAmount(request.amount());
        booking.setStatus(BookingStatus.PENDING);
        booking.setCreatedAt(LocalDateTime.now());

        DebitResponse debitResponse = walletService.debit(new DebitRequest(userId, request.amount()));
        if (debitResponse.success()) {
            booking.setStatus(BookingStatus.CONFIRMED);
            booking.setCreatedAt(LocalDateTime.now());
            seat.setStatus(SeatStatus.UNAVAILABLE);
            seatRepository.save(seat);
            Booking savedBooking = bookingRepository.save(booking);
            return toResponse(savedBooking);
        }

        booking.setStatus(BookingStatus.FAILED);
        seat.setStatus(SeatStatus.AVAILABLE);
        seatRepository.save(seat);
        Booking savedBooking = bookingRepository.save(booking);
        return toResponse(savedBooking);
    }

    public BookingResponse cancelBooking(final Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking", bookingId));

        booking.setStatus(BookingStatus.CANCELLED);
        booking.getSeat().setStatus(SeatStatus.AVAILABLE);
        seatRepository.save(booking.getSeat());

        Booking savedBooking = bookingRepository.save(booking);
        return toResponse(savedBooking);
    }

    private BookingResponse toResponse(final Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getUser().getId(),
                booking.getSeat().getId(),
                booking.getAmount(),
                booking.getStatus(),
                booking.getCreatedAt()
        );
    }
}
