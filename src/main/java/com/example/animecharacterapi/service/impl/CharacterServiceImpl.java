package com.example.animecharacterapi.service.impl;

import com.example.animecharacterapi.domain.Category;
import com.example.animecharacterapi.domain.Character;
import com.example.animecharacterapi.domain.CharacterStatus;
import com.example.animecharacterapi.dto.CharacterRequest;
import com.example.animecharacterapi.dto.CharacterResponse;
import com.example.animecharacterapi.exception.ResourceNotFoundException;
import com.example.animecharacterapi.repository.CategoryRepository;
import com.example.animecharacterapi.repository.CharacterRepository;
import com.example.animecharacterapi.service.CharacterService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CharacterServiceImpl implements CharacterService {

    private final CharacterRepository characterRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public CharacterResponse createCharacter(CharacterRequest request) {
        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + request.categoryId()));

        Character character = Character.builder()
                .name(request.name().trim())
                .role(request.role().trim())
                .status(request.status())
                .tags(request.tags() == null ? new ArrayList<>() : new ArrayList<>(request.tags()))
                .categoryId(category.getId())
                .build();

        Character saved = characterRepository.save(character);
        return toResponse(saved, category);
    }

    @Override
    public List<CharacterResponse> getAllCharacters() {
        return toResponses(characterRepository.findAll());
    }

    @Override
    public List<CharacterResponse> getByCategoryId(String categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));

        return characterRepository.findByCategoryId(categoryId).stream()
                .map(character -> toResponse(character, category))
                .toList();
    }

    @Override
    public List<CharacterResponse> searchByName(String name) {
        return toResponses(characterRepository.findByNameContainingIgnoreCase(name));
    }

    @Override
    public List<CharacterResponse> filterByStatus(CharacterStatus status) {
        return toResponses(characterRepository.findByStatus(status));
    }

    private List<CharacterResponse> toResponses(List<Character> characters) {
        Set<String> categoryIds = characters.stream()
                .map(Character::getCategoryId)
                .collect(Collectors.toCollection(HashSet::new));

        Map<String, Category> categoriesById = categoryRepository.findAllById(categoryIds).stream()
                .collect(Collectors.toMap(Category::getId, Function.identity()));

        return characters.stream()
                .map(character -> {
                    Category category = categoriesById.get(character.getCategoryId());
                    if (category == null) {
                        throw new ResourceNotFoundException("Category not found with id: " + character.getCategoryId());
                    }
                    return toResponse(character, category);
                })
                .toList();
    }

    private CharacterResponse toResponse(Character character) {
        Category category = categoryRepository.findById(character.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + character.getCategoryId()));
        return toResponse(character, category);
    }

    private CharacterResponse toResponse(Character character, Category category) {
        return new CharacterResponse(
                character.getId(),
                character.getName(),
                character.getRole(),
                character.getStatus(),
                character.getTags(),
                character.getCategoryId(),
                category.getName(),
                category.getAnimeId()
        );
    }
}
