package com.example.animecharacterapi.repository;

import com.example.animecharacterapi.domain.Category;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CategoryRepository extends MongoRepository<Category, String> {

    List<Category> findByAnimeId(String animeId);
}
