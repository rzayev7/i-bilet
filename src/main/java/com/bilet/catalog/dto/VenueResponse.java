package com.bilet.catalog.dto;

import com.bilet.catalog.entity.Venue;
import java.time.Instant;

public record VenueResponse(
        Long id,
        String name,
        String address,
        Instant createdAt
) {

    public static VenueResponse from(Venue venue) {
        return new VenueResponse(
                venue.getId(),
                venue.getName(),
                venue.getAddress(),
                venue.getCreatedAt()
        );
    }
}
