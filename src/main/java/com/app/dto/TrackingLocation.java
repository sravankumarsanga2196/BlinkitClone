package com.app.dto;


import lombok.Data;

@Data
public class TrackingLocation {

    private Long orderId;

    private Double latitude;

    private Double longitude;
}