package com.boardgames.boardgames.dto;

import lombok.*;

@Getter
@Setter
public class OrderItemRequest {

    private Long productId;
    private Integer quantity;
}
