package com.myproject.spring.smartpark.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LoginResponseDto(
        @JsonProperty("token")
        String token,

        @JsonProperty("message")
        String message
) {}

