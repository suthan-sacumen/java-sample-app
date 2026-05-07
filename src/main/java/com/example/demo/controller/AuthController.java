package com.example.demo.controller;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.TokenResponse;
import com.example.demo.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller handling authentication endpoints: login and token refresh.
 * Provides JWT-based authentication flow for the microservice.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Authenticates a user with the provided credentials and returns an access token.
     * On success, returns HTTP 200 with a JWT token.
     * On invalid credentials, the service layer will throw an appropriate exception
     * handled by global exception handling.
     */
    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        TokenResponse tokenResponse = authService.authenticate(loginRequest);
        return ResponseEntity.ok(tokenResponse);
    }

    /**
     * Refreshes an existing access token using a valid refresh token.
     * The refresh token is passed in the request body.
     */
    @PostMapping("/refresh")
    public ResponseEntity<TokenResponse> refresh(@Valid @RequestBody TokenRefreshRequest refreshRequest) {
        TokenResponse tokenResponse = authService.refreshToken(refreshRequest.getRefreshToken());
        return ResponseEntity.ok(tokenResponse);
    }
}