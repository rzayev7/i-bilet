package com.bilet.catalog.service.impl;

import com.bilet.catalog.dto.request.CreateEventRequestDTO;
import com.bilet.catalog.dto.response.EventResponseDTO;
import com.bilet.catalog.entity.Event;
import com.bilet.catalog.repository.EventRepository;
import com.bilet.catalog.service.EventService;
import com.bilet.common.exception.ResourceNotFoundException;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    @Override
    @Transactional
    public EventResponseDTO createEvent(CreateEventRequestDTO request) {
        Event event = new Event();
        event.setTitle(request.title().trim());
        event.setDescription(request.description());
        event.setCategory(request.category());
        event.setPosterUrl(request.posterUrl());

        Event saved = eventRepository.save(event);
        return EventResponseDTO.from(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public EventResponseDTO getEvent(UUID id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event", id));
        return EventResponseDTO.from(event);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EventResponseDTO> getEvents() {
        return eventRepository.findAll().stream()
                .map(EventResponseDTO::from)
                .toList();
    }
}
