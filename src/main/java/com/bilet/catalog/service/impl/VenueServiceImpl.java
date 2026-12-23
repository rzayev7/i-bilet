package com.bilet.catalog.service.impl;

import com.bilet.catalog.dto.request.CreateVenueRequestDTO;
import com.bilet.catalog.dto.response.VenueResponseDTO;
import com.bilet.catalog.entity.Venue;
import com.bilet.catalog.repository.VenueRepository;
import com.bilet.catalog.service.VenueService;
import com.bilet.common.exception.ResourceNotFoundException;
import java.util.List;
import java.util.UUID;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;

    @Override
    public VenueResponseDTO createVenue(CreateVenueRequestDTO request) {
        Venue venue = new Venue();
        venue.setName(request.name().trim());
        venue.setAddress(request.address().trim());

        Venue saved = venueRepository.save(venue);
        return VenueResponseDTO.from(saved);
    }

    @Override
    public VenueResponseDTO getVenue(UUID id) {
        Venue venue = venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue", id));
        return VenueResponseDTO.from(venue);
    }

    @Override
    public List<VenueResponseDTO> getVenues() {
        return venueRepository.findAll().stream()
                .map(VenueResponseDTO::from)
                .toList();
    }}
