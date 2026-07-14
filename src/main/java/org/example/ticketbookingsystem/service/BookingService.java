package org.example.ticketbookingsystem.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ticketbookingsystem.dto.BookingRequestDto;
import org.example.ticketbookingsystem.entity.Booking;
import org.example.ticketbookingsystem.entity.Event;
import org.example.ticketbookingsystem.exceptions.BookingException;
import org.example.ticketbookingsystem.repository.BookingRepository;
import org.example.ticketbookingsystem.util.BookingStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EventService eventService;
    private final BookingProcessor bookingProcessor;

    // 2. cancelBooking - отмена бронирования
    //    Должна атомарно обновлять статус брони и возвращать билеты
    @Transactional(
            propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 5,
            rollbackFor = Exception.class
    )
    public void cancelBooking(Long bookingId) {
        log.info("Cancelling booking with id: {}", bookingId);

        Booking bookingToCancel = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new EntityNotFoundException("ERROR: Booking not found with id: " + bookingId));

        if (!bookingToCancel.getStatus().equals(BookingStatus.CONFIRMED)) {
            throw new BookingException("ERROR: Booking is already cancelled or not confirmed");
        }

        Event event = eventService.getEventWithLock(bookingToCancel.getEvent().getId());

        event.setAvailableTickets(event.getAvailableTickets() + bookingToCancel.getTicketCount());

        bookingToCancel.setStatus(BookingStatus.CANCELLED);

        event.getBookingList().remove(bookingToCancel);

        log.info("Cancelling booking with id: {} is completed successfully", bookingId);
    }

    // 4. processBatchBookings - обработка нескольких бронирований в одной транзакции
    //    Используйте Propagation.REQUIRED и подходящий уровень изоляции
    @Transactional(
            propagation = Propagation.REQUIRED,
            isolation = Isolation.REPEATABLE_READ,
            timeout = 30,
            rollbackFor = Exception.class
    )
    public void processBatchBookings(List<BookingRequestDto> bookingList) {
        if (bookingList == null || bookingList.isEmpty()) {
            throw new IllegalArgumentException("ERROR: Booking requests list cannot be empty");
        }

        log.info("Processing batch bookings: {} requests", bookingList.size());

        for (BookingRequestDto booking : bookingList) {
            bookingProcessor.bookTickets(booking.eventId(), booking.customerEmail(), booking.ticketCount());
        }

        log.info("Batch processing completed successfully: {} bookings", bookingList.size());
    }
}
