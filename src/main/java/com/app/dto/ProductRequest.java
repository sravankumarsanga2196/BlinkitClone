package com.app.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest {

    private String productName;

    private String description;

    private BigDecimal price;

    private Integer stock;
    private String  category;

    private String imageUrl;

    private Long shopId;
}