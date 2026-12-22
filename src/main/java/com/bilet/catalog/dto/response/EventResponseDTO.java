package com.bilet.catalog.dto.response;

import com.bilet.catalog.entity.Event;
import com.bilet.catalog.enums.EventCategory;
import com.bilet.catalog.enums.EventStatus;
import java.time.Instant;

public record EventResponseDTO(
        Long id,
        String title,
        String description,
        EventCategory category,
        String posterUrl,
        EventStatus status,
        Instant createdAt,
        Instant updatedAt
) {

    public static EventResponseDTO from(Event event) {
        return new EventResponseDTO(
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
