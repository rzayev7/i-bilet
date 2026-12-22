package com.bilet.catalog.dto.response;

import com.bilet.catalog.entity.Venue;
import java.time.Instant;
import java.util.UUID;

public record VenueResponseDTO(
        UUID id,
        String name,
        String address,
        Instant createdAt
) {

    public static VenueResponseDTO from(Venue venue) {
        return new VenueResponseDTO(
                venue.getId(),
                venue.getName(),
                venue.getAddress(),
                venue.getCreatedAt()
        );
    }
}
