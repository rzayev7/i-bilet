package com.bilet.catalog.service;

import com.bilet.catalog.dto.request.CreateVenueRequestDTO;
import com.bilet.catalog.dto.response.VenueResponseDTO;
import java.util.List;
import java.util.UUID;

public interface VenueService {

    VenueResponseDTO createVenue(CreateVenueRequestDTO request);

    VenueResponseDTO getVenue(UUID id);

    List<VenueResponseDTO> getVenues();
}
