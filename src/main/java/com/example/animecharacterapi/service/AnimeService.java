package com.example.animecharacterapi.service;

import com.example.animecharacterapi.dto.AnimeRequest;
import com.example.animecharacterapi.dto.AnimeResponse;
import java.util.List;

public interface AnimeService {

    AnimeResponse createAnime(AnimeRequest request);

    List<AnimeResponse> getAllAnime();

    AnimeResponse getAnimeById(String id);
}
