package com.example.animecharacterapi.repository;

import com.example.animecharacterapi.domain.Anime;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AnimeRepository extends MongoRepository<Anime, String> {
}
