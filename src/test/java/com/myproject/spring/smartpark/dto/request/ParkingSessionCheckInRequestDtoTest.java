package com.myproject.spring.smartpark.dto.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParkingSessionCheckInRequestDtoTest {
    @Test
    void testParkingSessionCheckInRequestDto() {
        String licensePlate = "ABC-1234";
        String lotId = "LOT-001";

        ParkingSessionCheckInRequestDto dto = new ParkingSessionCheckInRequestDto(licensePlate, lotId);

        assertEquals(licensePlate, dto.licensePlate());
        assertEquals(lotId, dto.lotId());
    }
}
