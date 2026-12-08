package com.boardgames.boardgames.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.boardgames.boardgames.model.Image;

public interface ImageRepository extends JpaRepository<Image, Long> {

    List<Image> findByProductId(Long productId);
}
