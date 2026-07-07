package com.app.service;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.dto.LoginRequest;
import com.app.dto.RegisterRequest;
import com.app.dto.VerifyOtpRequest;

import com.app.entity.OtpVerification;
import com.app.entity.Role;
import com.app.entity.User;

import com.app.repository.OtpRepository;
import com.app.repository.UserRepository;

import com.app.security.JwtService;
import com.app.util.OtpUtil;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class AuthService {

    private final UserRepository userRepository;

    private final OtpRepository otpRepository;

    // FIXED
    private final PasswordEncoder passwordEncoder;

    private final EmailService emailService;

    private final JwtService jwtService;

    public String register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already exists";
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .verified(false)
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        String otp = OtpUtil.generateOtp();

        // DELETE OLD OTP
        otpRepository.deleteByEmail(request.getEmail());

        OtpVerification verification = OtpVerification.builder()
                .email(request.getEmail())
                .otp(otp)
                .expiryTime(LocalDateTime.now().plusMinutes(5))
                .build();

        otpRepository.save(verification);

        emailService.sendOtpEmail(
                request.getEmail(),
                otp
        );

        return "OTP sent successfully";
    }

    @Transactional
    public String verifyOtp(String email, String otp) {

        OtpVerification savedOtp =
                otpRepository.findTopByEmailOrderByIdDesc(email)
                        .orElseThrow(() ->
                                new RuntimeException("OTP not found"));

        if (!savedOtp.getOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        user.setVerified(true);

        userRepository.save(user);

        // DELETE OTP AFTER SUCCESS
        otpRepository.delete(savedOtp);

        return "OTP Verified Successfully";
    }
    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(
                request.getEmail()
        ).orElseThrow();

        if (!user.isVerified()) {
            return "Please verify OTP first";
        }

        boolean matches = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );

        if (!matches) {
            return "Invalid credentials";
        }

        return jwtService.generateToken(user.getEmail());
    }
}