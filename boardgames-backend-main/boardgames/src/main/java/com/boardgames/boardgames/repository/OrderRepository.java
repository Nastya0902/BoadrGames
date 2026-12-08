package com.boardgames.boardgames.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.boardgames.boardgames.model.Order;
import com.boardgames.boardgames.model.OrderStatus;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserId(Long userId);

    List<Order> findByStatus(OrderStatus status);
}
