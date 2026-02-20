package com.zest.productapi.service.impl;

import com.zest.productapi.entity.RefreshToken;
import com.zest.productapi.entity.User;
import com.zest.productapi.repository.RefreshTokenRepository;
import com.zest.productapi.service.RefreshTokenService;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final RefreshTokenRepository repository;

    @Value("${jwt.refresh-token-expiration:86400000}") // 24 hours default
    private Long refreshDurationMs;

    @Transactional
    @Override
    public RefreshToken createRefreshToken(User user) {
        log.info("Creating refresh token for user: {}", user.getUsername());

        // Delete any existing tokens for this user
        try {
            repository.deleteByUser(user);
            log.debug("Deleted existing refresh tokens for user: {}", user.getUsername());
        } catch (Exception e) {
            log.error("Error deleting existing tokens: {}", e.getMessage());
        }

        // Create new token
        RefreshToken token = RefreshToken.builder()
                .user(user)
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plusMillis(refreshDurationMs))
                .build();

        RefreshToken savedToken = repository.save(token);
        log.info("Refresh token created successfully for user: {}", user.getUsername());

        return savedToken;
    }

    @Override
    @Transactional
    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.getExpiryDate().isBefore(Instant.now())) {
            log.warn("Refresh token expired for user: {}", token.getUser().getUsername());
            repository.delete(token);
            throw new RuntimeException("Refresh token expired. Please login again.");
        }
        return token;
    }

    @Override
    @Transactional
    public void deleteByUser(User user) {
        log.info("Deleting all refresh tokens for user: {}", user.getUsername());
        repository.deleteByUser(user);
    }
}