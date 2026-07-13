package org.example.ticketbookingsystem.dto;

public record BookingRequestDto(
        Long eventId,
        String customerEmail,
        Integer ticketCount
) {
}
