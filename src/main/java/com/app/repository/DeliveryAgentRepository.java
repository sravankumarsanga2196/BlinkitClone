package com.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.DeliveryAgent;

public interface DeliveryAgentRepository
        extends JpaRepository<DeliveryAgent, Long> {
}