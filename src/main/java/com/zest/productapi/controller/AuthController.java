package com.zest.productapi.controller;

import com.zest.productapi.dto.*;
import com.zest.productapi.entity.RefreshToken;
import com.zest.productapi.entity.User;
import com.zest.productapi.repository.RefreshTokenRepository;
import com.zest.productapi.repository.UserRepository;
import com.zest.productapi.security.JwtUtil;
import com.zest.productapi.service.RefreshTokenService;
import com.zest.productapi.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final RefreshTokenService refreshTokenService;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );

            User user = userRepository.findByUsername(request.getUsername())
                    .orElseThrow();

            String accessToken = jwtUtil.generateAccessToken(user.getUsername());
            RefreshToken refreshToken =
                    refreshTokenService.createRefreshToken(user);

            return new ApiResponse<>(
                    true,
                    "Login successful",
                    AuthResponse.builder()
                            .accessToken(accessToken)
                            .refreshToken(refreshToken.getToken())
                            .build()
            );
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    @PostMapping("/refresh")
    public ApiResponse<AuthResponse> refresh(
            @Valid @RequestBody RefreshTokenRequest request) {

        RefreshToken token = refreshTokenRepository
                .findByToken(request.getRefreshToken())
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));

        refreshTokenService.verifyExpiration(token);

        User user = token.getUser();

        String newAccessToken =
                jwtUtil.generateAccessToken(user.getUsername());

        RefreshToken newRefresh =
                refreshTokenService.createRefreshToken(user);

        return new ApiResponse<>(
                true,
                "Token refreshed",
                AuthResponse.builder()
                        .accessToken(newAccessToken)
                        .refreshToken(newRefresh.getToken())
                        .build()
        );
    }
}
