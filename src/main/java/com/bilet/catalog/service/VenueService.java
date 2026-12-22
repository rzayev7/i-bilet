package com.bilet.catalog.service;

import com.bilet.catalog.dto.CreateVenueRequest;
import com.bilet.catalog.dto.VenueResponse;
import java.util.List;

public interface VenueService {

    VenueResponse createVenue(CreateVenueRequest request);

    VenueResponse getVenue(Long id);

    List<VenueResponse> getVenues();
}
