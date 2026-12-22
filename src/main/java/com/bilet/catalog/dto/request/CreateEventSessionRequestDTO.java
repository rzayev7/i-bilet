package com.bilet.catalog.dto.request;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record CreateEventSessionRequestDTO(

        @NotNull
        UUID eventId,

        @NotNull
        UUID venueId,

        @NotNull
        @Future
        Instant startsAt,

        Instant endsAt,

        @NotNull
        @PositiveOrZero
        @Digits(integer = 8, fraction = 2)
        BigDecimal price
) {
}