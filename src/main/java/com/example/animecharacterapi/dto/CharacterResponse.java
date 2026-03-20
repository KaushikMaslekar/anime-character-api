package com.example.animecharacterapi.dto;

import com.example.animecharacterapi.domain.CharacterStatus;
import java.util.List;

public record CharacterResponse(
        String id,
        String name,
        String role,
        CharacterStatus status,
        List<String> tags,
        String categoryId,
        String categoryName,
        String animeId
        ) {

}
