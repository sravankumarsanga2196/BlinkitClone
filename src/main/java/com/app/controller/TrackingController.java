package com.app.controller;


import lombok.RequiredArgsConstructor;

import org.springframework.messaging.handler.annotation.MessageMapping;

import org.springframework.messaging.handler.annotation.SendTo;

import org.springframework.stereotype.Controller;

import com.app.dto.TrackingLocation;

@Controller
@RequiredArgsConstructor
public class TrackingController {

    @MessageMapping("/tracking")

    @SendTo("/topic/location")

    public TrackingLocation trackOrder(

            TrackingLocation location

    ) {

        return location;
    }
}