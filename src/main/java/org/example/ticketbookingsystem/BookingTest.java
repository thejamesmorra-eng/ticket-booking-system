package org.example.ticketbookingsystem;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ticketbookingsystem.dto.BookingRequestDto;
import org.example.ticketbookingsystem.entity.Booking;
import org.example.ticketbookingsystem.entity.Event;
import org.example.ticketbookingsystem.exceptions.SoldOutException;
import org.example.ticketbookingsystem.repository.BookingRepository;
import org.example.ticketbookingsystem.repository.EventRepository;
import org.example.ticketbookingsystem.service.BookingProcessor;
import org.example.ticketbookingsystem.service.BookingService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class BookingTest {

    private final BookingService bookingService;
    private final EventRepository eventRepository;
    private final BookingProcessor bookingProcessor;
    private final BookingRepository bookingRepository;

//    @PostConstruct
//    public void testTransactions() {
//        if (eventRepository.count() == 0) {
//            log.info("====================START INITIALIZING EVENTS====================");
//
//            Event cinema = Event.builder()
//                    .name("Cinema")
//                    .availableTickets(100)
//                    .build();
//            eventRepository.save(cinema);
//
//            Event concert = Event.builder()
//                    .name("Concert")
//                    .availableTickets(150)
//                    .build();
//            eventRepository.save(concert);
//
//            Event race = Event.builder()
//                    .name("Race")
//                    .availableTickets(300)
//                    .build();
//            eventRepository.save(race);
//
//            log.info("====================EVENTS INITIALIZING COMPLETED====================");
//        }
//
//        log.info("====================START INITIALIZING BOOKING LIST====================");
//
//        List<BookingRequestDto> bookingList = List.of(
//                new BookingRequestDto(1L, "pop@mail.ru", 1),
//                new BookingRequestDto(1L, "get@mail.ru", 2),
//                new BookingRequestDto(1L, "delete@mail.ru", 3)
//        );
//
//        log.info("====================BOOKING LIST INITIALIZING COMPLETED====================");
//
//        log.info("====================STARTING QUERY TESTS====================");
//
//        testQuery1_SuccessBooking();
//        testQuery2_FailedBookingNotEnoughTickets();
//        testQuery3_ConcurrentBookingBookingList(bookingList);
//        testQuery4_CancelBooking();
//
//        log.info("====================ALL TESTS COMPLETED====================");
//    }
//
//    // - Успешное бронирование
//    public void testQuery1_SuccessBooking() {
//        try {
//            log.info("====================BOOKING TEST STARTED====================");
//
//            bookingProcessor.bookTickets(2L, "ivan@mail.ru", 2);
//            bookingProcessor.bookTickets(1L, "bob@mail.ru", 2);
//            bookingProcessor.bookTickets(3L, "pasha@mail.ru", 3);
//
//            log.info("====================BOOKING TEST COMPLETED====================");
//        } catch (Exception e) {
//            log.info("====================BOOKING TEST FAILED====================");
//            log.info(e.getMessage());
//        }
//    }
//
//    // - Бронирование при недостатке билетов (должен быть откат)
//    public void testQuery2_FailedBookingNotEnoughTickets() {
//        try {
//            log.info("====================FAILED BOOKING TEST STARTED====================");
//
//            bookingProcessor.bookTickets(1L, "rich@mail.ru", 1000);
//
//        } catch (SoldOutException e) {
//            log.info("====================FAILED BOOKING TEST COMPLETED====================");
//            log.info(e.getMessage());
//        } catch (Exception e) {
//            log.info("====================FAILED BOOKING TEST FAILED====================");
//            log.info(e.getMessage());
//        }
//    }
//
//    // - Одновременные бронирования (проверьте изоляцию)
//    public void testQuery3_ConcurrentBookingBookingList(List<BookingRequestDto> bookingList) {
//        try {
//            log.info("====================CONCURRENT BOOKING TEST STARTED====================");
//
//            bookingService.processBatchBookings(bookingList);
//
//            Event event = eventRepository.findById(1L).get();
//            log.info("Remaining tickets: {}", event.getAvailableTickets()); // 40
//            log.info("Bookings count: {}", bookingRepository.count()); // 3
//
//            log.info("====================CONCURRENT BOOKING TEST COMPLETED====================");
//        } catch (Exception e) {
//            log.info("====================CONCURRENT BOOKING TEST FAILED====================");
//            log.info(e.getMessage());
//        }
//    }
//
//    // - Отмену бронирования
//    public void testQuery4_CancelBooking() {
//        try {
//            log.info("====================BOOKING CANCELLING TEST STARTED====================");
//
//            Event eventBefore = eventRepository.findById(1L).get();
//            Booking booking = bookingRepository.findById(2L).get();
//            log.info("Available tickets before cancelling {} tickets from booking with id: {} is: {}",
//                    booking.getTicketCount(),
//                    2L,
//                    eventBefore.getAvailableTickets());
//
//            bookingService.cancelBooking(2L);
//
//            Event eventAfter = eventRepository.findById(1L).get();
//            log.info("Available tickets after cancelling {} tickets from booking with id: {} is: {}",
//                    booking.getTicketCount(),
//                    2L,
//                    eventAfter.getAvailableTickets());
//
//            log.info("====================BOOKING CANCELLING TEST COMPLETED====================");
//        } catch (Exception e) {
//            log.info("====================BOOKING CANCELLING TEST FAILED====================");
//            log.info(e.getMessage());
//        }
//    }
}