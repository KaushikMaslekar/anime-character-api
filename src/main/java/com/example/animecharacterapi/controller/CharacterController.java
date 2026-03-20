package com.example.animecharacterapi.controller;

import com.example.animecharacterapi.domain.CharacterStatus;
import com.example.animecharacterapi.dto.CharacterRequest;
import com.example.animecharacterapi.dto.CharacterResponse;
import com.example.animecharacterapi.service.CharacterService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/characters")
@RequiredArgsConstructor
@Validated
public class CharacterController {

    private final CharacterService characterService;

    @PostMapping
    public ResponseEntity<CharacterResponse> createCharacter(@Valid @RequestBody CharacterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(characterService.createCharacter(request));
    }

    @GetMapping
    public List<CharacterResponse> getAllCharacters() {
        return characterService.getAllCharacters();
    }

    @GetMapping("/by-category/{categoryId}")
    public List<CharacterResponse> getByCategory(@PathVariable String categoryId) {
        return characterService.getByCategoryId(categoryId);
    }

    @GetMapping("/search")
    public List<CharacterResponse> searchByName(@RequestParam @NotBlank String name) {
        return characterService.searchByName(name.trim());
    }

    @GetMapping("/filter")
    public List<CharacterResponse> filterByStatus(@RequestParam CharacterStatus status) {
        return characterService.filterByStatus(status);
    }
}
