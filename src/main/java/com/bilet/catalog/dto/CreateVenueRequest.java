package com.bilet.catalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateVenueRequest(

        @NotBlank
        @Size(max = 10)
        String name,

        @NotBlank
        @Size(max = 300)
        String address
) {
}
