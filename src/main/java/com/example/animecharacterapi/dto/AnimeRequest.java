package com.example.animecharacterapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AnimeRequest(
        @NotBlank(message = "Anime name is required")
        @Size(max = 120, message = "Anime name must be at most 120 characters")
        String name
        ) {

}
