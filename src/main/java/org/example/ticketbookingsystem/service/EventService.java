package org.example.ticketbookingsystem.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.ticketbookingsystem.entity.Event;
import org.example.ticketbookingsystem.repository.EventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    // 3. getEventWithLock - получение события с пессимистической блокировкой
    //    Используйте @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Transactional(readOnly = true)
    public Event getEventWithLock(Long eventId) {
        return eventRepository.findByIdWithLock(eventId)
                .orElseThrow(() -> new EntityNotFoundException("ERROR: Event not found with id: " + eventId));
    }
}
