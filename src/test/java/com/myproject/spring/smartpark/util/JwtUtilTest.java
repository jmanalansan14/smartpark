package com.myproject.spring.smartpark.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {

    private JwtUtil jwtUtil;

    @BeforeEach
    void setup() {
        jwtUtil = new JwtUtil();
    }

    @Test
    void generateToken_shouldReturnNonNullToken() {
        String username = "testuser";

        String token = jwtUtil.generateToken(username);

        assertNotNull(token);
        assertFalse(token.isEmpty());
        assertTrue(token.length() > 0);
    }

    @Test
    void generateToken_shouldReturnDifferentTokensForDifferentUsers() {
        String token1 = jwtUtil.generateToken("user1");
        String token2 = jwtUtil.generateToken("user2");

        assertNotEquals(token1, token2);
    }

    @Test
    void generateToken_shouldContainUsernameInToken() {
        String username = "testuser";

        String token = jwtUtil.generateToken(username);
        String extractedUsername = jwtUtil.extractUsername(token);

        assertEquals(username, extractedUsername);
    }

    @Test
    void extractUsername_shouldReturnCorrectUsername() {
        String username = "admin";
        String token = jwtUtil.generateToken(username);

        String extractedUsername = jwtUtil.extractUsername(token);

        assertEquals(username, extractedUsername);
    }

    @Test
    void extractUsername_shouldHandleDifferentUsernames() {
        String[] usernames = {"user1", "admin", "test@example.com", "user_with_underscore"};

        for (String username : usernames) {
            String token = jwtUtil.generateToken(username);
            String extractedUsername = jwtUtil.extractUsername(token);
            assertEquals(username, extractedUsername);
        }
    }

    @Test
    void validateToken_shouldReturnTrueForValidToken() {
        String username = "testuser";
        String token = jwtUtil.generateToken(username);

        boolean isValid = jwtUtil.validateToken(token);

        assertTrue(isValid);
    }

    @Test
    void validateToken_shouldReturnFalseForInvalidToken() {
        String invalidToken = "invalid.jwt.token";

        boolean isValid = jwtUtil.validateToken(invalidToken);

        assertFalse(isValid);
    }

    @Test
    void validateToken_shouldReturnFalseForNullToken() {
        boolean isValid = jwtUtil.validateToken(null);

        assertFalse(isValid);
    }

    @Test
    void validateToken_shouldReturnFalseForEmptyToken() {
        boolean isValid = jwtUtil.validateToken("");

        assertFalse(isValid);
    }

    @Test
    void validateToken_shouldReturnFalseForMalformedToken() {
        String malformedToken = "not.a.jwt.token";

        boolean isValid = jwtUtil.validateToken(malformedToken);

        assertFalse(isValid);
    }

    @Test
    void extractUsername_shouldThrowExceptionForInvalidToken() {
        String invalidToken = "invalid.token";

        assertThrows(Exception.class, () -> jwtUtil.extractUsername(invalidToken));
    }

    @Test
    void extractUsername_shouldThrowExceptionForNullToken() {
        assertThrows(Exception.class, () -> jwtUtil.extractUsername(null));
    }

    @Test
    void extractUsername_shouldThrowExceptionForEmptyToken() {
        assertThrows(Exception.class, () -> jwtUtil.extractUsername(""));
    }

    @Test
    void generateToken_shouldHandleSpecialCharactersInUsername() {
        String username = "user@domain.com";
        String token = jwtUtil.generateToken(username);
        String extractedUsername = jwtUtil.extractUsername(token);

        assertEquals(username, extractedUsername);
    }

    @Test
    void generateToken_shouldHandleLongUsername() {
        String longUsername = "a".repeat(100);
        String token = jwtUtil.generateToken(longUsername);
        String extractedUsername = jwtUtil.extractUsername(token);

        assertEquals(longUsername, extractedUsername);
    }
}
