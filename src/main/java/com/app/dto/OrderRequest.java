package com.app.dto;

import lombok.Data;

@Data
public class OrderRequest {

    private Long userId;

    private Long cartId;
}