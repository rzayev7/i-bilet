package com.bilet.catalog.service;

import com.bilet.catalog.dto.request.CreateEventRequestDTO;
import com.bilet.catalog.dto.response.EventResponseDTO;
import java.util.List;

public interface EventService {

    EventResponseDTO createEvent(CreateEventRequestDTO request);

    EventResponseDTO getEvent(Long id);

    List<EventResponseDTO> getEvents();
}
