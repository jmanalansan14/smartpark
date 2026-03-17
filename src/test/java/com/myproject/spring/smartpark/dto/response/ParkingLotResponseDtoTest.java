package com.myproject.spring.smartpark.dto.response;

import com.myproject.spring.smartpark.entity.ParkingLot;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ParkingLotResponseDtoTest {
    @Test
    void testParkingLotResponseDto() {
        String lotId = "LOT-001";
        String location = "Test Location";
        int capacity = 100;
        int occupiedSpaces = 50;
        double costPerMinute = 2.5;

        ParkingLotResponseDto dto = new ParkingLotResponseDto(lotId, location, capacity, occupiedSpaces, costPerMinute);

        assertEquals(lotId, dto.lotId());
        assertEquals(location, dto.location());
        assertEquals(capacity, dto.capacity());
        assertEquals(occupiedSpaces, dto.occupiedSpaces());
        assertEquals(costPerMinute, dto.costPerMinute());
    }

    @Test
    void testParkingLotResponseDtoFromEntity() {
        ParkingLot lot = new ParkingLot();
        lot.setLotId("LOT-001");
        lot.setLocation("Test Location");
        lot.setCapacity(100);
        lot.setOccupiedSpaces(50);
        lot.setCostPerMinute(2.5);

        ParkingLotResponseDto dto = ParkingLotResponseDto.fromEntity(lot);

        assertNotNull(dto);
        assertEquals("LOT-001", dto.lotId());
        assertEquals("Test Location", dto.location());
        assertEquals(100, dto.capacity());
        assertEquals(50, dto.occupiedSpaces());
        assertEquals(2.5, dto.costPerMinute());
    }

    @Test
    void testParkingLotResponseDtoFromEntityWithFullCapacity() {
        ParkingLot lot = new ParkingLot();
        lot.setLotId("LOT-FULL");
        lot.setLocation("Test Location");
        lot.setCapacity(75);
        lot.setOccupiedSpaces(75);
        lot.setCostPerMinute(4.0);

        ParkingLotResponseDto dto = ParkingLotResponseDto.fromEntity(lot);

        assertEquals(75, dto.occupiedSpaces());
        assertEquals(75, dto.capacity());
        assertEquals(dto.occupiedSpaces(), dto.capacity(), "Lot should be at full capacity");
    }
}
