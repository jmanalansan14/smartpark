package com.myproject.spring.smartpark.controller;

import com.myproject.spring.smartpark.dto.response.LoginResponseDto;
import com.myproject.spring.smartpark.service.AuthService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock
    private AuthService authService;

    @InjectMocks
    private UserController userController;

    @Test
    void login_shouldReturnLoginResponse() {
        String username = "admin";
        String password = "password123";
        String expectedToken = "jwt.token.here";

        given(authService.login(username, password)).willReturn(expectedToken);

        ResponseEntity<LoginResponseDto> response = userController.login(username, password);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(expectedToken, response.getBody().token());
        assertEquals("Login successful", response.getBody().message());
    }

    @Test
    void login_shouldHandleDifferentCredentials() {
        String username = "user";
        String password = "pass";
        String token = "different.token";

        given(authService.login(username, password)).willReturn(token);

        ResponseEntity<LoginResponseDto> response = userController.login(username, password);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(token, response.getBody().token());
    }

    @Test
    void login_shouldThrowExceptionWhenAuthServiceThrows() {
        String username = "invalid";
        String password = "invalid";

        given(authService.login(username, password)).willThrow(new RuntimeException("Invalid credentials"));

        assertThrows(RuntimeException.class, () -> {
            userController.login(username, password);
        });
    }
}

