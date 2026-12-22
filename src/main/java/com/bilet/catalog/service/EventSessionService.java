package com.bilet.catalog.service;

import com.bilet.catalog.dto.request.CreateEventSessionRequestDTO;
import com.bilet.catalog.dto.response.EventSessionResponseDTO;

public interface EventSessionService {

    EventSessionResponseDTO createSession(CreateEventSessionRequestDTO request);
}