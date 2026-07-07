package com.app.dto;

import com.app.entity.ShopCategory;

import lombok.Data;

@Data
public class ShopRequest {

    private String shopName;

    private String ownerName;

    private String email;

    private String phone;

    private String address;

    private Double latitude;

    private Double longitude;

    private ShopCategory category;
}