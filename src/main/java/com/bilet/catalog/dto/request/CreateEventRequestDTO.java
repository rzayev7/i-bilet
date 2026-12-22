package com.bilet.catalog.dto.request;

import com.bilet.catalog.enums.EventCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateEventRequestDTO(

        @NotBlank
        @Size(max = 200)
        String title,

        String description,

        @NotNull
        EventCategory category,

        @Size(max = 500)
        String posterUrl
) {
}
