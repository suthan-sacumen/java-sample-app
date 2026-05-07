package com.example.demo.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.security.Key;
import java.util.Base64;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link JwtTokenProvider}.
 *
 * Verifies token generation, validation, and claim extraction.
 */
class JwtTokenProviderTest {

    private JwtTokenProvider jwtTokenProvider;
    private Key signingKey;
    private String secretBase64;

    @BeforeEach
    void setUp() {
        // Generate a strong HS512 key
        signingKey = Keys.secretKeyFor(SignatureAlgorithm.HS512);
        secretBase64 = Base64.getEncoder().encodeToString(signingKey.getEncoded());
        // Expiration of 1 hour for standard tests
        jwtTokenProvider = new JwtTokenProvider(secretBase64, 3_600_000L);
    }

    @Test
    void generateToken_shouldReturnNonNullNonEmptyToken() {
        String token = jwtTokenProvider.generateToken("testuser");
        assertNotNull(token);
        assertFalse(token.isEmpty());
    }

    @Test
    void generateToken_shouldContainExpectedClaims() {
        String username = "john_doe";
        String token = jwtTokenProvider.generateToken(username);

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(signingKey)
                .build()
                .parseClaimsJws(token)
                .getBody();

        assertEquals(username, claims.getSubject());
        assertNotNull(claims.getIssuedAt());
        assertNotNull(claims.getExpiration());
        assertTrue(claims.getExpiration().after(claims.getIssuedAt()));
    }

    @Test
    void validateToken_withValidToken_shouldReturnTrue() {
        String token = jwtTokenProvider.generateToken("user");
        assertTrue(jwtTokenProvider.validateToken(token));
    }

    @Test
    void validateToken_withExpiredToken_shouldReturnFalse() {
        // Create a token that expired 1 second ago using the same signing key
        String expiredToken = Jwts.builder()
                .setSubject("user")
                .setIssuedAt(new Date(System.currentTimeMillis() - 2000))
                .setExpiration(new Date(System.currentTimeMillis() - 1000))
                .signWith(signingKey)
                .compact();

        assertFalse(jwtTokenProvider.validateToken(expiredToken));
    }

    @Test
    void validateToken_withMalformedToken_shouldReturnFalse() {
        assertFalse(jwtTokenProvider.validateToken("not.a.valid.jwt"));
    }

    @Test
    void validateToken_withWrongSignature_shouldReturnFalse() {
        // Sign with a different key
        Key otherKey = Keys.secretKeyFor(SignatureAlgorithm.HS512);
        String tamperedToken = Jwts.builder()
                .setSubject("user")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 60000))
                .signWith(otherKey)
                .compact();

        assertFalse(jwtTokenProvider.validateToken(tamperedToken));
    }

    @Test
    void validateToken_withEmptyToken_shouldReturnFalse() {
        assertFalse(jwtTokenProvider.validateToken(""));
    }

    @Test
    void validateToken_withNullToken_shouldReturnFalse() {
        assertFalse(jwtTokenProvider.validateToken(null));
    }

    @Test
    void getUsernameFromToken_withValidToken_shouldReturnCorrectUsername() {
        String username = "alice";
        String token = jwtTokenProvider.generateToken(username);
        assertEquals(username, jwtTokenProvider.getUsernameFromToken(token));
    }

    @Test
    void getUsernameFromToken_withInvalidToken_shouldThrowException() {
        String invalidToken = "invalid.token";
        assertThrows(RuntimeException.class, () -> jwtTokenProvider.getUsernameFromToken(invalidToken));
    }
}