package com.example.animecharacterapi.dto;

import com.example.animecharacterapi.domain.CharacterStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public record CharacterRequest(
        @NotBlank(message = "Character name is required")
        @Size(max = 120, message = "Character name must be at most 120 characters")
        String name,
        @NotBlank(message = "Role is required")
        @Size(max = 80, message = "Role must be at most 80 characters")
        String role,
        @NotNull(message = "Status is required")
        CharacterStatus status,
        List<@NotBlank(message = "Tag cannot be blank") String> tags,
        @NotBlank(message = "Category ID is required")
        String categoryId
        ) {

}
