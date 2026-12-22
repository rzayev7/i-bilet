package com.bilet.catalog.dto;

import com.bilet.catalog.entity.Event;
import com.bilet.catalog.enums.EventCategory;
import com.bilet.catalog.enums.EventStatus;
import java.time.Instant;

public record EventResponse(
        Long id,
        String title,
        String description,
        EventCategory category,
        String posterUrl,
        EventStatus status,
        Instant createdAt,
        Instant updatedAt
) {

    public static EventResponse from(Event event) {
        return new EventResponse(
                event.getId(),
                event.getTitle(),
                event.getDescription(),
                event.getCategory(),
                event.getPosterUrl(),
                event.getStatus(),
                event.getCreatedAt(),
                event.getUpdatedAt()
        );
    }
}
