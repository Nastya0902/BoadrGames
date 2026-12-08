package com.boardgames.boardgames.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;
import java.util.List;

import com.boardgames.boardgames.model.OrderStatus;

@Getter
@Setter
public class OrderDTO {

    private Long id;
    private LocalDateTime createdAt;
    private OrderStatus status;

    private BigDecimal totalPrice;

    private List<OrderItemDTO> items;
}
