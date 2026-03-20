package com.example.animecharacterapi.service.impl;

import com.example.animecharacterapi.domain.Anime;
import com.example.animecharacterapi.dto.AnimeRequest;
import com.example.animecharacterapi.dto.AnimeResponse;
import com.example.animecharacterapi.exception.ResourceNotFoundException;
import com.example.animecharacterapi.repository.AnimeRepository;
import com.example.animecharacterapi.service.AnimeService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnimeServiceImpl implements AnimeService {

    private final AnimeRepository animeRepository;

    @Override
    public AnimeResponse createAnime(AnimeRequest request) {
        Anime anime = Anime.builder()
                .name(request.name().trim())
                .build();

        Anime saved = animeRepository.save(anime);
        return toResponse(saved);
    }

    @Override
    public List<AnimeResponse> getAllAnime() {
        return animeRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public AnimeResponse getAnimeById(String id) {
        Anime anime = animeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Anime not found with id: " + id));
        return toResponse(anime);
    }

    private AnimeResponse toResponse(Anime anime) {
        return new AnimeResponse(anime.getId(), anime.getName());
    }
}
