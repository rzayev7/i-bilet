package com.bilet.catalog.controller;

import com.bilet.catalog.dto.request.CreateEventRequestDTO;
import com.bilet.catalog.dto.response.EventResponseDTO;
import com.bilet.catalog.service.EventService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @PostMapping
    public ResponseEntity<EventResponseDTO> createEvent(@Valid @RequestBody CreateEventRequestDTO request) {
        EventResponseDTO created = eventService.createEvent(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/{id}/publish")
    public EventResponseDTO publishEvent(@PathVariable UUID id) {
        return eventService.publishEvent(id);
    }

    @PostMapping("/{id}/cancel")
    public EventResponseDTO cancelEvent(@PathVariable UUID id) {
        return eventService.cancelEvent(id);
    }

    @GetMapping("/{id}")
    public EventResponseDTO getEvent(@PathVariable UUID id) {
        return eventService.getEvent(id);
    }

    @GetMapping
    public List<EventResponseDTO> getEvents() {
        return eventService.getEvents();
    }
}
