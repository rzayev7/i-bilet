package com.bilet.catalog.service;

import com.bilet.catalog.dto.CreateEventRequest;
import com.bilet.catalog.dto.EventResponse;
import java.util.List;

public interface EventService {

    EventResponse createEvent(CreateEventRequest request);

    EventResponse getEvent(Long id);

    List<EventResponse> getEvents();
}
