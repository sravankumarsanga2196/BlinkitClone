package com.app.controller;


import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import com.app.entity.DeliveryAgent;
import com.app.service.DeliveryAgentService;

@RestController
@RequestMapping("/delivery")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryAgentService service;

    @PutMapping("/location")

    public DeliveryAgent updateLocation(

            @RequestParam Long agentId,
            @RequestParam Double latitude,
            @RequestParam Double longitude

    ) {

        return service.updateLocation(
                agentId,
                latitude,
                longitude
        );
    }
}