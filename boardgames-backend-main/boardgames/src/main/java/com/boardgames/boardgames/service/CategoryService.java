package com.boardgames.boardgames.service;

import java.util.List;
import java.util.Optional;
import com.boardgames.boardgames.dto.CategoryDTO;
import com.boardgames.boardgames.model.Category;

public interface CategoryService {
    Category save(Category category);
    Optional<Category> findById(Long id);
    List<Category> findAll();
    void deleteById(Long id);

    CategoryDTO createCategory(CategoryDTO categoryDTO);
    CategoryDTO updateCategory(Long id, CategoryDTO categoryDTO);
    void deleteCategory(Long id);
    List<CategoryDTO> getAllCategories();
    CategoryDTO getCategoryById(Long id);
}