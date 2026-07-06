package org.example.ticketbookingsystem;

import jakarta.annotation.PostConstruct;
import org.example.ticketbookingsystem.service.BookingService;
import org.springframework.stereotype.Component;

@Component
public class BookingTest {

    private final BookingService bookingService;

    public BookingTest(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostConstruct
    public void testTransactions() {

    }
}
