package com.boardgames.boardgames.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.boardgames.boardgames.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
