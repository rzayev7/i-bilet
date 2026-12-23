package com.bilet.catalog.service;

import com.bilet.catalog.dto.request.CreateEventSessionRequestDTO;
import com.bilet.catalog.dto.response.EventSessionResponseDTO;

import java.util.List;

public interface EventSessionService {

    EventSessionResponseDTO createSession(CreateEventSessionRequestDTO request);

    List<EventSessionResponseDTO> getSessions();
}