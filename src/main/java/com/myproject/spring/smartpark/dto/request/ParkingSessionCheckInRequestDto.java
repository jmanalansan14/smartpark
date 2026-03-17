package com.myproject.spring.smartpark.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

public record ParkingSessionCheckInRequestDto(
        @Schema(example = "ABC-1234")
        String licensePlate,

        @Schema(example = "LOT-001")
        String lotId
) {}
