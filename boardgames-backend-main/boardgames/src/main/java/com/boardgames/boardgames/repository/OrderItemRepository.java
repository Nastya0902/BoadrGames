package com.boardgames.boardgames.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.boardgames.boardgames.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
