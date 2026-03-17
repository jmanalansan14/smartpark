package com.myproject.spring.smartpark.controller;

import com.myproject.spring.smartpark.dto.response.LoginResponseDto;
import com.myproject.spring.smartpark.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Authenticate users and generate token")
public class UserController {

    private final AuthService authService;

    @Operation(summary = "Authenticate and verify the user, and generate token")
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestParam String username, @RequestParam String password) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new LoginResponseDto(authService.login(username, password), "Login successful"));
    }
}
