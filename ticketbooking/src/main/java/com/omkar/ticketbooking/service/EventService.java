package com.omkar.ticketbooking.service;

import com.omkar.ticketbooking.dto.EventCreateRequest;
import com.omkar.ticketbooking.dto.EventCreateResponse;
import com.omkar.ticketbooking.entity.Event;
import com.omkar.ticketbooking.entity.Seat;
import com.omkar.ticketbooking.entity.SeatStatus;
import com.omkar.ticketbooking.repository.EventRepository;
import com.omkar.ticketbooking.repository.SeatRepository;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final SeatRepository seatRepository;

    public EventCreateResponse createEvent(final EventCreateRequest request) {

        Event event = new Event();

        event.setName(request.name());
        event.setVenue(request.venue());
        event.setEventTime(request.eventTime());
        event.setNumberOfSeats(request.noOfSeats());

        Event savedEvent = eventRepository.save(event);

        List<Seat> seats = new ArrayList<>();
        for (int seatIndex = 1; seatIndex <= request.noOfSeats(); seatIndex++) {
            Seat seat = new Seat();
            seat.setEvent(savedEvent);
            seat.setSeatNumber(String.valueOf(seatIndex));
            seat.setStatus(SeatStatus.AVAILABLE);
            seats.add(seat);
        }
        seatRepository.saveAll(seats);

        return new EventCreateResponse(
                savedEvent.getId(),
                savedEvent.getName(),
                savedEvent.getVenue(),
                savedEvent.getEventTime(),
                savedEvent.getNumberOfSeats()
        );
    }
}
