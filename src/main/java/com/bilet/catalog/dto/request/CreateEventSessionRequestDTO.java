package com.bilet.catalog.dto.request;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.time.Instant;

public record CreateEventSessionRequestDTO(

        @NotNull
        Long eventId,

        @NotNull
        Long venueId,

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