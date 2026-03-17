package com.myproject.spring.smartpark.dto.response;

import com.myproject.spring.smartpark.entity.ParkingLot;
import com.myproject.spring.smartpark.entity.ParkingSession;
import com.myproject.spring.smartpark.entity.Vehicle;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ParkingSessionResponseDtoTest {
    @Test
    void testParkingSessionResponseDto() {
        Long sessionId = 1L;
        String licensePlate = "ABC-1234";
        String lotId = "LOT-001";
        LocalDateTime checkInTime = LocalDateTime.of(2026, 3, 17, 10, 0);
        LocalDateTime checkOutTime = LocalDateTime.of(2026, 3, 17, 12, 0);
        Double totalCost = 50.0;
        boolean isVehicleParked = false;
        boolean isVehicleOverstayed = false;

        ParkingSessionResponseDto dto = new ParkingSessionResponseDto(
                sessionId, licensePlate, lotId, checkInTime, checkOutTime, totalCost, isVehicleParked, isVehicleOverstayed
        );

        assertEquals(sessionId, dto.sessionId());
        assertEquals(licensePlate, dto.licensePlate());
        assertEquals(lotId, dto.lotId());
        assertEquals(checkInTime, dto.checkInTime());
        assertEquals(checkOutTime, dto.checkOutTime());
        assertEquals(totalCost, dto.totalCost());
        assertFalse(dto.isVehicleParked());
        assertFalse(dto.isVehicleOverstayed());
    }

    @Test
    void testParkingSessionResponseDtoVehicleParked() {
        ParkingSessionResponseDto dto = new ParkingSessionResponseDto(
                1L, "ABC-1234", "LOT-001",
                LocalDateTime.of(2026, 3, 17, 10, 0),
                null,
                0.0,
                true,
                false
        );

        assertTrue(dto.isVehicleParked(), "Vehicle should be parked");
        assertNull(dto.checkOutTime(), "CheckOut time should be null for parked vehicles");
    }

    @Test
    void testParkingSessionResponseDtoFromEntity() {
        // Create mock entities
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("ABC-1234");

        ParkingLot lot = new ParkingLot();
        lot.setLotId("LOT-001");

        ParkingSession session = new ParkingSession();
        session.setId(1L);
        session.setVehicle(vehicle);
        session.setParkingLot(lot);
        session.setCheckInTime(LocalDateTime.of(2026, 3, 17, 10, 0));
        session.setCheckOutTime(LocalDateTime.of(2026, 3, 17, 12, 0));
        session.setTotalCost(50.0);
        session.setIsVehicleParked(false);
        session.setIsVehicleOverstayed(false);

        ParkingSessionResponseDto dto = ParkingSessionResponseDto.fromEntity(session);

        assertNotNull(dto);
        assertEquals(1L, dto.sessionId());
        assertEquals("ABC-1234", dto.licensePlate());
        assertEquals("LOT-001", dto.lotId());
        assertEquals(LocalDateTime.of(2026, 3, 17, 10, 0), dto.checkInTime());
        assertEquals(LocalDateTime.of(2026, 3, 17, 12, 0), dto.checkOutTime());
        assertEquals(50.0, dto.totalCost());
        assertFalse(dto.isVehicleParked());
        assertFalse(dto.isVehicleOverstayed());
    }

    @Test
    void testParkingSessionResponseDtoFromEntityWhileVehicleParked() {
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("DEF-5678");

        ParkingLot lot = new ParkingLot();
        lot.setLotId("LOT-002");

        ParkingSession session = new ParkingSession();
        session.setId(2L);
        session.setVehicle(vehicle);
        session.setParkingLot(lot);
        session.setCheckInTime(LocalDateTime.of(2026, 3, 17, 14, 30));
        session.setCheckOutTime(null);
        session.setTotalCost(0.0);
        session.setIsVehicleParked(true);
        session.setIsVehicleOverstayed(false);

        ParkingSessionResponseDto dto = ParkingSessionResponseDto.fromEntity(session);

        assertEquals(2L, dto.sessionId());
        assertEquals("DEF-5678", dto.licensePlate());
        assertNull(dto.checkOutTime());
        assertTrue(dto.isVehicleParked());
        assertFalse(dto.isVehicleOverstayed());
    }
}
