package com.example.animecharacterapi.repository;

import com.example.animecharacterapi.domain.Character;
import com.example.animecharacterapi.domain.CharacterStatus;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CharacterRepository extends MongoRepository<Character, String> {

    List<Character> findByCategoryId(String categoryId);

    List<Character> findByNameContainingIgnoreCase(String name);

    List<Character> findByStatus(CharacterStatus status);
}
