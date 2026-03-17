package com.myproject.spring.smartpark.dto.response;

import java.time.LocalDateTime;

public record ErrorResponseDto(
        LocalDateTime dateTimestamp,
        int status,
        String error,
        String message,
        String path
) {}
