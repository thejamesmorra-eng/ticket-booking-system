package org.example.ticketbookingsystem.repository;

import org.example.ticketbookingsystem.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
