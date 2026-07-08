package org.example.ticketbookingsystem.service;

import org.example.ticketbookingsystem.entity.Booking;
import org.example.ticketbookingsystem.repository.BookingRepository;
import org.example.ticketbookingsystem.repository.EventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BookingService {

    private final EventRepository eventRepository;
    private final BookingRepository bookingRepository;

    public BookingService(EventRepository eventRepository, BookingRepository bookingRepository) {
        this.eventRepository = eventRepository;
        this.bookingRepository = bookingRepository;
    }

    // TODO: Создайте методы:

    // 1. bookTickets - бронирование билетов с проверкой доступности
    //    Используйте @Transactional с подходящими параметрами
    //    Проверяйте доступное количество билетов
    //    Обновляйте количество доступных билетов
    //    Создайте запись бронирования
    @Transactional
    public String bookTickets(String customerEmail, Integer tickerCount) {
        Booking booking = new Booking(customerEmail, tickerCount, "PAY");
    }

    // 2. cancelBooking - отмена бронирования
    //    Должна атомарно обновлять статус брони и возвращать билеты

    // 3. getEventWithLock - получение события с пессимистической блокировкой
    //    Используйте @Lock(LockModeType.PESSIMISTIC_WRITE)

    // 4. processBatchBookings - обработка нескольких бронирований в одной транзакции
    //    Используйте Propagation.REQUIRED и подходящий уровень изоляции
}
