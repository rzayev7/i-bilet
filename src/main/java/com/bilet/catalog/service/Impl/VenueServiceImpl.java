package com.bilet.catalog.service.Impl;

import com.bilet.catalog.dto.CreateVenueRequest;
import com.bilet.catalog.dto.VenueResponse;
import com.bilet.catalog.entity.Venue;
import com.bilet.catalog.repository.VenueRepository;
import com.bilet.catalog.service.VenueService;
import com.bilet.common.exception.ResourceNotFoundException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;

    @Override
    @Transactional
    public VenueResponse createVenue(CreateVenueRequest request) {
        Venue venue = new Venue();
        venue.setName(request.name().trim());
        venue.setAddress(request.address().trim());

        Venue saved = venueRepository.save(venue);
        return VenueResponse.from(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public VenueResponse getVenue(Long id) {
        Venue venue = venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue", id));
        return VenueResponse.from(venue);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VenueResponse> getVenues() {
        return venueRepository.findAll().stream()
                .map(VenueResponse::from)
                .toList();
    }
}
