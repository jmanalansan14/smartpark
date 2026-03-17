package com.myproject.spring.smartpark.dto.response;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ErrorResponseDtoTest {
    @Test
    void testErrorResponseDto() {
        LocalDateTime timestamp = LocalDateTime.of(2026, 3, 17, 10, 0);
        int status = 404;
        String error = "Not Found";
        String message = "Resource not found";
        String path = "/api/parking-lots/LOT-999";

        ErrorResponseDto dto = new ErrorResponseDto(timestamp, status, error, message, path);

        assertEquals(timestamp, dto.dateTimestamp());
        assertEquals(status, dto.status());
        assertEquals(error, dto.error());
        assertEquals(message, dto.message());
        assertEquals(path, dto.path());
    }

    @Test
    void testErrorResponseDtoWithDifferentStatusCodes() {
        LocalDateTime timestamp = LocalDateTime.now();

        // Test 400 Bad Request
        ErrorResponseDto badRequest = new ErrorResponseDto(
                timestamp, 400, "Bad Request", "Invalid parameters", "/api/vehicles"
        );
        assertEquals(400, badRequest.status());
        assertEquals("Bad Request", badRequest.error());

        // Test 500 Internal Server Error
        ErrorResponseDto serverError = new ErrorResponseDto(
                timestamp, 500, "Internal Server Error", "An unexpected error occurred", "/api/sessions"
        );
        assertEquals(500, serverError.status());
        assertEquals("Internal Server Error", serverError.error());

        // Test 409 Conflict
        ErrorResponseDto conflict = new ErrorResponseDto(
                timestamp, 409, "Conflict", "Parking lot at full capacity", "/api/parking-lots/LOT-001"
        );
        assertEquals(409, conflict.status());
    }
}

