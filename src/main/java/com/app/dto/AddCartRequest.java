package com.app.dto;

import lombok.Data;

@Data
public class AddCartRequest {

    private Long productId;

    private Integer quantity;
}