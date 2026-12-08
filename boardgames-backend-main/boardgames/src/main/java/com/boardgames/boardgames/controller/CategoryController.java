package com.boardgames.boardgames.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.boardgames.boardgames.dto.CategoryDTO;
import com.boardgames.boardgames.model.Category;
import com.boardgames.boardgames.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<Category> getAll() {
        return categoryService.findAll();
    }

    @PostMapping
    public Category create(@RequestBody Category category) {
        return categoryService.save(category);
    }
}
