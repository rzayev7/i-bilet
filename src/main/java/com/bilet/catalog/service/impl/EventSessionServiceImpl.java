package com.bilet.catalog.service.impl;

import com.bilet.catalog.dto.request.CreateEventSessionRequestDTO;
import com.bilet.catalog.dto.response.EventSessionResponseDTO;
import com.bilet.catalog.entity.Event;
import com.bilet.catalog.entity.EventSession;
import com.bilet.catalog.entity.Venue;
import com.bilet.catalog.repository.EventRepository;
import com.bilet.catalog.repository.EventSessionRepository;
import com.bilet.catalog.repository.VenueRepository;
import com.bilet.catalog.service.EventSessionService;
import com.bilet.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EventSessionServiceImpl implements EventSessionService {

    private final EventSessionRepository eventSessionRepository;
    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;

    private final EntityManagerFactory entityManagerFactory;

    @Override
    public EventSessionResponseDTO createSession(CreateEventSessionRequestDTO request) {
        Event event = eventRepository.findById(request.eventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event", request.eventId()));
        Venue venue = venueRepository.findById(request.venueId())
                .orElseThrow(() -> new ResourceNotFoundException("Venue", request.venueId()));

        EventSession session = new EventSession();
        session.setEvent(event);
        session.setVenue(venue);
        session.setStartsAt(request.startsAt());
        session.setEndsAt(request.endsAt());
        session.setPrice(request.price());

        EventSession saved = eventSessionRepository.save(session);
        return EventSessionResponseDTO.from(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EventSessionResponseDTO> getSessions() {
        return eventSessionRepository.findAll().stream()
                .map(EventSessionResponseDTO::from)
                .toList();
    }

}
