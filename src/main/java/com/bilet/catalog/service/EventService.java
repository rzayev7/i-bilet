package com.bilet.catalog.service;

import com.bilet.catalog.dto.request.CreateEventRequestDTO;
import com.bilet.catalog.dto.response.EventResponseDTO;
import java.util.List;
import java.util.UUID;

public interface EventService {

    EventResponseDTO createEvent(CreateEventRequestDTO request);

    EventResponseDTO getEvent(UUID id);

    List<EventResponseDTO> getEvents();

    EventResponseDTO publishEvent(UUID id);

    EventResponseDTO cancelEvent(UUID id);
}
