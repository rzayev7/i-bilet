package com.bilet.catalog.controller;

import com.bilet.catalog.dto.request.CreateVenueRequestDTO;
import com.bilet.catalog.dto.response.VenueResponseDTO;
import com.bilet.catalog.service.VenueService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/venues")
@RequiredArgsConstructor
public class VenueController {

    private final VenueService venueService;

    @PostMapping
    public ResponseEntity<VenueResponseDTO> createVenue(@Valid @RequestBody CreateVenueRequestDTO request) {
        VenueResponseDTO created = venueService.createVenue(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public VenueResponseDTO getVenue(@PathVariable UUID id) {
        return venueService.getVenue(id);
    }

    @GetMapping
    public List<VenueResponseDTO> getVenues() {
        return venueService.getVenues();
    }
}
