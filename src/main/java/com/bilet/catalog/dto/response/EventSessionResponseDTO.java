package com.bilet.catalog.dto.response;

import com.bilet.catalog.entity.EventSession;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record EventSessionResponseDTO(
        UUID id,
        UUID eventId,
        String eventTitle,
        UUID venueId,
        String venueName,
        Instant startsAt,
        Instant endsAt,
        BigDecimal price,
        Instant createdAt
) {

    public static EventSessionResponseDTO from(EventSession session) {
        return new EventSessionResponseDTO(
                session.getId(),
                session.getEvent().getId(),
                session.getEvent().getTitle(),
                session.getVenue().getId(),
                session.getVenue().getName(),
                session.getStartsAt(),
                session.getEndsAt(),
                session.getPrice(),
                session.getCreatedAt()
        );
    }
}