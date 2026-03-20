package com.example.animecharacterapi.service.impl;

import com.example.animecharacterapi.domain.Anime;
import com.example.animecharacterapi.domain.Category;
import com.example.animecharacterapi.dto.CategoryRequest;
import com.example.animecharacterapi.dto.CategoryResponse;
import com.example.animecharacterapi.exception.ResourceNotFoundException;
import com.example.animecharacterapi.repository.AnimeRepository;
import com.example.animecharacterapi.repository.CategoryRepository;
import com.example.animecharacterapi.service.CategoryService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final AnimeRepository animeRepository;

    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        Anime anime = animeRepository.findById(request.animeId())
                .orElseThrow(() -> new ResourceNotFoundException("Anime not found with id: " + request.animeId()));

        Category category = Category.builder()
                .name(request.name().trim())
                .animeId(anime.getId())
                .build();

        Category saved = categoryRepository.save(category);
        return toResponse(saved, anime);
    }

    @Override
    public List<CategoryResponse> getByAnimeId(String animeId) {
        Anime anime = animeRepository.findById(animeId)
                .orElseThrow(() -> new ResourceNotFoundException("Anime not found with id: " + animeId));

        return categoryRepository.findByAnimeId(animeId).stream()
                .map(category -> toResponse(category, anime))
                .toList();
    }

    private CategoryResponse toResponse(Category category, Anime anime) {
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getAnimeId(),
                anime.getName()
        );
    }
}
