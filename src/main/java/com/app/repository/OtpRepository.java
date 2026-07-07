package com.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.OtpVerification;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<OtpVerification, Long> {

	Optional<OtpVerification> findTopByEmailOrderByIdDesc(String email);
	
    void deleteByEmail(String email);
}