package com.example.animecharacterapi.controller;

import com.example.animecharacterapi.dto.AnimeRequest;
import com.example.animecharacterapi.dto.AnimeResponse;
import com.example.animecharacterapi.service.AnimeService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/anime")
@RequiredArgsConstructor
public class AnimeController {

    private final AnimeService animeService;

    @PostMapping
    public ResponseEntity<AnimeResponse> createAnime(@Valid @RequestBody AnimeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(animeService.createAnime(request));
    }

    @GetMapping
    public List<AnimeResponse> getAllAnime() {
        return animeService.getAllAnime();
    }

    @GetMapping("/{id}")
    public AnimeResponse getAnimeById(@PathVariable String id) {
        return animeService.getAnimeById(id);
    }
}
