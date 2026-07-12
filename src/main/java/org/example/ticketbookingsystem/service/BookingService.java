package org.example.ticketbookingsystem.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.ticketbookingsystem.entity.Booking;
import org.example.ticketbookingsystem.entity.Event;
import org.example.ticketbookingsystem.exceptions.SoldOutException;
import org.example.ticketbookingsystem.repository.BookingRepository;
import org.example.ticketbookingsystem.repository.EventRepository;
import org.example.ticketbookingsystem.util.BookingStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingService {

    private final EventRepository eventRepository;
    private final BookingRepository bookingRepository;

    @Transactional(propagation = Propagation.REQUIRED,
                    isolation = Isolation.READ_COMMITTED,
                    timeout = 5,
                    rollbackFor = Exception.class)
    public void bookTickets(Long eventId, String customerEmail, int ticketCount) {
        if (ticketCount <= 0) {
            throw new IllegalArgumentException("Ticket count must be positive");
        }

        Event event = getEventWithLock(eventId);

        if (event.getAvailableTickets() < ticketCount) {
            throw new SoldOutException("Not enough tickets. Available: " +
                    event.getAvailableTickets() + ", Requested: " + ticketCount);
        }
        event.setAvailableTickets(event.getAvailableTickets() - ticketCount);

        Booking booking = Booking.builder()
                .customerEmail(customerEmail)
                .ticketCount(ticketCount)
                .status(BookingStatus.CONFIRMED)
                .event(event)
                .build();

        event.getBookingList().add(booking);

        bookingRepository.save(booking);
    }

    // 2. cancelBooking - отмена бронирования
    //    Должна атомарно обновлять статус брони и возвращать билеты
    @Transactional
    public void cancelBooking(Long bookingId) {
        Booking bookingToCancel = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new EntityNotFoundException("Booking not found with id: " + bookingId));

        Event event = eventRepository.findByIdWithLock(bookingToCancel.getEvent().getId())
                        .orElseThrow(() -> new EntityNotFoundException("Event not found"));

        bookingToCancel.setStatus(BookingStatus.CANCELLED);

        event.setAvailableTickets(event.getAvailableTickets() + bookingToCancel.getTicketCount());
    }

    public Event getEventWithLock(Long eventId) {
        return eventRepository.findByIdWithLock(eventId)
                .orElseThrow(() -> new EntityNotFoundException("Event not found with id: " + eventId));
    }

    // 4. processBatchBookings - обработка нескольких бронирований в одной транзакции
    //    Используйте Propagation.REQUIRED и подходящий уровень изоляции
}
