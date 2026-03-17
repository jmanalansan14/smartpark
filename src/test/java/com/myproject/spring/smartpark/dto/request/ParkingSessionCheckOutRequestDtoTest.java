package com.myproject.spring.smartpark.dto.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParkingSessionCheckOutRequestDtoTest {
    @Test
    void testParkingSessionCheckOutRequestDto() {
        String licensePlate = "ABC-1234";

        ParkingSessionCheckOutRequestDto dto = new ParkingSessionCheckOutRequestDto(licensePlate);

        assertEquals(licensePlate, dto.licensePlate());
    }
}
