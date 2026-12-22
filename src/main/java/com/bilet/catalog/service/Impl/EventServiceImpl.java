package com.bilet.catalog.service.Impl;

import com.bilet.catalog.dto.CreateEventRequest;
import com.bilet.catalog.dto.EventResponse;
import com.bilet.catalog.entity.Event;
import com.bilet.catalog.repository.EventRepository;
import com.bilet.catalog.service.EventService;
import com.bilet.common.exception.ResourceNotFoundException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    @Override
    @Transactional
    public EventResponse createEvent(CreateEventRequest request) {
        Event event = new Event();
        event.setTitle(request.title().trim());
        event.setDescription(request.description());
        event.setCategory(request.category());
        event.setPosterUrl(request.posterUrl());

        Event saved = eventRepository.save(event);
        return EventResponse.from(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public EventResponse getEvent(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event", id));
        return EventResponse.from(event);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EventResponse> getEvents() {
        return eventRepository.findAll().stream()
                .map(EventResponse::from)
                .toList();
    }
}
