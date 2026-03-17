package com.myproject.spring.smartpark.dto.request;

import com.myproject.spring.smartpark.dto.response.*;
import com.myproject.spring.smartpark.entity.ParkingLot;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ParkingLotRequestDtoTest {
    @Test
    void testParkingLotRequestDto() {
        String lotId = "LOT-001";
        String location = "Test Location";
        int capacity = 100;
        double costPerMinute = 2.5;

        ParkingLotRequestDto dto = new ParkingLotRequestDto(lotId, location, capacity, costPerMinute);

        assertEquals(lotId, dto.lotId());
        assertEquals(location, dto.location());
        assertEquals(capacity, dto.capacity());
        assertEquals(costPerMinute, dto.costPerMinute());
    }

    @Test
    void testParkingLotRequestDtoToEntity() {
        String lotId = "LOT-001";
        String location = "Test Location";
        int capacity = 100;
        double costPerMinute = 2.5;

        ParkingLotRequestDto dto = new ParkingLotRequestDto(lotId, location, capacity, costPerMinute);
        ParkingLot lot = dto.toEntity();

        assertNotNull(lot);
        assertEquals(lotId, lot.getLotId());
        assertEquals(location, lot.getLocation());
        assertEquals(capacity, lot.getCapacity());
        assertEquals(0, lot.getOccupiedSpaces());
        assertEquals(costPerMinute, lot.getCostPerMinute());
    }

    @Test
    void testParkingLotRequestDtoInitializesOccupiedSpacesToZero() {
        ParkingLotRequestDto dto = new ParkingLotRequestDto("LOT-002", "BGC", 50, 3.0);
        ParkingLot lot = dto.toEntity();

        assertEquals(0, lot.getOccupiedSpaces(), "Occupied spaces should be initialized to 0");
    }

    @Test
    void testParkingLotRequestDtoToEntityToResponseDto() {
        ParkingLotRequestDto requestDto = new ParkingLotRequestDto("LOT-001", "Test Location", 100, 2.5);
        ParkingLot lot = requestDto.toEntity();
        ParkingLotResponseDto responseDto = ParkingLotResponseDto.fromEntity(lot);

        assertEquals(requestDto.lotId(), responseDto.lotId());
        assertEquals(requestDto.location(), responseDto.location());
        assertEquals(requestDto.capacity(), responseDto.capacity());
        assertEquals(requestDto.costPerMinute(), responseDto.costPerMinute());
    }
}
