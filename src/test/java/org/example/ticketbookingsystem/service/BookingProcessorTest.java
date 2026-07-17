package org.example.ticketbookingsystem.service;

import org.example.ticketbookingsystem.entity.Event;
import org.example.ticketbookingsystem.repository.BookingRepository;
import org.example.ticketbookingsystem.repository.EventRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class BookingProcessorTest {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BookingProcessor bookingProcessor;

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:15-alpine")
            .withDatabaseName("testdb")
            .withUsername("testuser")
            .withPassword("testpass");

    @AfterEach
    void cleanup() {
        // Гарантируем, что после теста база точно пустая (даже если упал)
        bookingRepository.deleteAll();
        eventRepository.deleteAll();
    }

    @Test
    void bookTickets() {
        Event event = Event.builder()
                .name("Race")
                .availableTickets(300)
                .build();
        eventRepository.save(event);

        bookingProcessor.bookTickets(event.getId(), "ivan@mail.ru", 10);

        assertEquals(1, bookingRepository.count());
    }
}