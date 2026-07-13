package org.example.ticketbookingsystem.service;

import lombok.RequiredArgsConstructor;
import org.example.ticketbookingsystem.entity.Booking;
import org.example.ticketbookingsystem.entity.Event;
import org.example.ticketbookingsystem.exceptions.SoldOutException;
import org.example.ticketbookingsystem.repository.BookingRepository;
import org.example.ticketbookingsystem.util.BookingStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(
        propagation = Propagation.REQUIRED,
        isolation = Isolation.READ_COMMITTED,
        timeout = 5,
        rollbackFor = Exception.class
)
public class BookingProcessor {

    private final EventService eventService;
    private final BookingRepository bookingRepository;

    // 1. bookTickets - бронирование билетов с проверкой доступности
    //    Используйте @Transactional с подходящими параметрами
    //    Проверяйте доступное количество билетов
    //    Обновляйте количество доступных билетов
    //    Создайте запись бронирования
    public void bookTickets(Long eventId, String customerEmail, int ticketCount) {
        if (customerEmail.isBlank()) {
            throw new IllegalArgumentException("ERROR: Not valid email value");
        }

        if (ticketCount <= 0) {
            throw new IllegalArgumentException("ERROR: Ticket count must be positive");
        }

        Event event = eventService.getEventWithLock(eventId);

        if (event.getAvailableTickets() < ticketCount) {
            throw new SoldOutException("ERROR: Not enough tickets. Available: " +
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
}
