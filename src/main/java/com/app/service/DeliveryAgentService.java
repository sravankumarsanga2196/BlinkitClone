package com.app.service;


import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import com.app.entity.DeliveryAgent;
import com.app.repository.DeliveryAgentRepository;

@Service
@RequiredArgsConstructor
public class DeliveryAgentService {

    private final DeliveryAgentRepository repository;

    public DeliveryAgent updateLocation(

            Long agentId,
            Double latitude,
            Double longitude

    ) {

        DeliveryAgent agent =
                repository.findById(agentId)
                        .orElseThrow();

        agent.setLatitude(latitude);
        agent.setLongitude(longitude);

        return repository.save(agent);
    }
}