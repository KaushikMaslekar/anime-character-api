package com.example.animecharacterapi.service;

import com.example.animecharacterapi.dto.CategoryRequest;
import com.example.animecharacterapi.dto.CategoryResponse;
import java.util.List;

public interface CategoryService {

    CategoryResponse createCategory(CategoryRequest request);

    List<CategoryResponse> getByAnimeId(String animeId);
}
