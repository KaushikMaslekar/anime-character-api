package com.example.animecharacterapi.service;

import com.example.animecharacterapi.domain.CharacterStatus;
import com.example.animecharacterapi.dto.CharacterRequest;
import com.example.animecharacterapi.dto.CharacterResponse;
import java.util.List;

public interface CharacterService {

    CharacterResponse createCharacter(CharacterRequest request);

    List<CharacterResponse> getAllCharacters();

    List<CharacterResponse> getByCategoryId(String categoryId);

    List<CharacterResponse> searchByName(String name);

    List<CharacterResponse> filterByStatus(CharacterStatus status);
}
