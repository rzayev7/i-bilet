package com.bilet.catalog.controller;

import com.bilet.catalog.dto.request.CreateEventSessionRequestDTO;
import com.bilet.catalog.dto.response.EventSessionResponseDTO;
import com.bilet.catalog.service.EventSessionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/sessions")
@RequiredArgsConstructor
public class EventSessionController {

    private final EventSessionService eventSessionService;

    @PostMapping
    public ResponseEntity<EventSessionResponseDTO> createSession(@Valid @RequestBody CreateEventSessionRequestDTO request) {
        EventSessionResponseDTO created = eventSessionService.createSession(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}