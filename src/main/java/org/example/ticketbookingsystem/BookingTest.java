package org.example.ticketbookingsystem;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.example.ticketbookingsystem.entity.Event;
import org.example.ticketbookingsystem.repository.EventRepository;
import org.example.ticketbookingsystem.service.BookingProcessor;
import org.example.ticketbookingsystem.service.BookingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookingTest {

    private static final Logger log = LoggerFactory.getLogger(BookingTest.class);
    private final BookingService bookingService;
    private final EventRepository eventRepository;
    private final BookingProcessor bookingProcessor;

    @PostConstruct
    public void testTransactions() {
        if (eventRepository.count() == 0) {
            log.info("====================START INITIALIZING EVENTS====================");

            Event cinema = Event.builder()
                    .name("Cinema")
                    .availableTickets(100)
                    .build();
            eventRepository.save(cinema);

            Event concert = Event.builder()
                    .name("Concert")
                    .availableTickets(150)
                    .build();
            eventRepository.save(concert);

            Event race = Event.builder()
                    .name("Race")
                    .availableTickets(300)
                    .build();
            eventRepository.save(race);

            log.info("====================EVENTS INITIALIZING COMPLETED====================");
        }

        log.info("====================STARTING QUERY TESTS====================");

        //testQuery1_SuccessBooking();
        //testQuery2_FaledBookinNotEnaughTickets();
        //testQuery3_ConcurrentBooking();
        testQuery4_CancelBooking();

        log.info("====================ALL TESTS COMPLETED====================");
    }

    // - Успешное бронирование
    public void testQuery1_SuccessBooking() {
        try {
            log.info("====================BOOKING TEST STARTED====================");

            bookingProcessor.bookTickets(2L, "ivan@mail.ru", 2);
            bookingProcessor.bookTickets(1L, "bob@mail.ru", 2);
            bookingProcessor.bookTickets(3L, "pasha@mail.ru", 3);

            log.info("====================BOOKING TEST COMPLETED====================");
        } catch (Exception e) {
            log.info("====================BOOKING TEST FAILED====================");
            log.info(e.getMessage());
        }
    }

    // - Бронирование при недостатке билетов (должен быть откат)
    // - Одновременные бронирования (проверьте изоляцию)

    // - Отмену бронирования
    public void testQuery4_CancelBooking() {
        try {
            log.info("====================BOOKING CANCELLING TEST STARTED====================");

            bookingService.cancelBooking(1L);

            log.info("====================BOOKING CANCELLING TEST COMPLETED====================");
        } catch (Exception e) {
            log.info("====================BOOKING CANCELLING TEST FAILED====================");
            log.info(e.getMessage());
        }
    }
}