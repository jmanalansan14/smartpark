package com.myproject.spring.smartpark.controller;

import com.myproject.spring.smartpark.dto.request.ParkingSessionCheckInRequestDto;
import com.myproject.spring.smartpark.dto.request.ParkingSessionCheckOutRequestDto;
import com.myproject.spring.smartpark.dto.response.ParkingSessionResponseDto;
import com.myproject.spring.smartpark.entity.ParkingLot;
import com.myproject.spring.smartpark.entity.ParkingSession;
import com.myproject.spring.smartpark.entity.Vehicle;
import com.myproject.spring.smartpark.service.ParkingSessionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class ParkingSessionControllerTest {

    @Mock
    private ParkingSessionService parkingSessionService;

    @InjectMocks
    private ParkingSessionController parkingSessionController;

    private ParkingSession parkingSession;
    private Vehicle vehicle;
    private ParkingLot parkingLot;

    @BeforeEach
    void setup() {
        vehicle = new Vehicle();
        vehicle.setLicensePlate("ABC-1234");

        parkingLot = new ParkingLot();
        parkingLot.setLotId("LOT-001");

        parkingSession = new ParkingSession();
        parkingSession.setId(1L);
        parkingSession.setVehicle(vehicle);
        parkingSession.setParkingLot(parkingLot);
        parkingSession.setCheckInTime(LocalDateTime.of(2026, 3, 17, 10, 0));
        parkingSession.setCheckOutTime(null);
        parkingSession.setTotalCost(0.0);
        parkingSession.setIsVehicleParked(true);
        parkingSession.setIsVehicleOverstayed(false);
    }

    @Test
    void checkIn_shouldReturnCreatedParkingSession() {
        ParkingSessionCheckInRequestDto request = new ParkingSessionCheckInRequestDto("ABC-1234", "LOT-001");

        given(parkingSessionService.checkIn("ABC-1234", "LOT-001")).willReturn(parkingSession);

        ResponseEntity<ParkingSessionResponseDto> response = parkingSessionController.checkIn(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().sessionId());
        assertEquals("ABC-1234", response.getBody().licensePlate());
        assertEquals("LOT-001", response.getBody().lotId());
        assertEquals(LocalDateTime.of(2026, 3, 17, 10, 0), response.getBody().checkInTime());
        assertNull(response.getBody().checkOutTime());
        assertEquals(0.0, response.getBody().totalCost());
        assertTrue(response.getBody().isVehicleParked());
    }

    @Test
    void checkIn_shouldHandleDifferentLicensePlatesAndLots() {
        ParkingSessionCheckInRequestDto request = new ParkingSessionCheckInRequestDto("XYZ-7890", "LOT-002");

        ParkingSession differentSession = new ParkingSession();
        Vehicle differentVehicle = new Vehicle();
        differentVehicle.setLicensePlate("XYZ-7890");
        ParkingLot differentLot = new ParkingLot();
        differentLot.setLotId("LOT-002");

        differentSession.setId(2L);
        differentSession.setVehicle(differentVehicle);
        differentSession.setParkingLot(differentLot);
        differentSession.setCheckInTime(LocalDateTime.of(2026, 3, 17, 14, 30));
        differentSession.setCheckOutTime(null);
        differentSession.setTotalCost(0.0);
        differentSession.setIsVehicleParked(true);
        differentSession.setIsVehicleOverstayed(false);

        given(parkingSessionService.checkIn("XYZ-7890", "LOT-002")).willReturn(differentSession);

        ResponseEntity<ParkingSessionResponseDto> response = parkingSessionController.checkIn(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2L, response.getBody().sessionId());
        assertEquals("XYZ-7890", response.getBody().licensePlate());
        assertEquals("LOT-002", response.getBody().lotId());
    }

    @Test
    void checkOut_shouldReturnUpdatedParkingSession() {
        ParkingSessionCheckOutRequestDto request = new ParkingSessionCheckOutRequestDto("ABC-1234");

        ParkingSession checkedOutSession = new ParkingSession();
        checkedOutSession.setId(1L);
        checkedOutSession.setVehicle(vehicle);
        checkedOutSession.setParkingLot(parkingLot);
        checkedOutSession.setCheckInTime(LocalDateTime.of(2026, 3, 17, 10, 0));
        checkedOutSession.setCheckOutTime(LocalDateTime.of(2026, 3, 17, 12, 0));
        checkedOutSession.setTotalCost(50.0);
        checkedOutSession.setIsVehicleParked(false);
        checkedOutSession.setIsVehicleOverstayed(false);

        given(parkingSessionService.checkOut("ABC-1234")).willReturn(checkedOutSession);

        ResponseEntity<ParkingSessionResponseDto> response = parkingSessionController.checkOut(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().sessionId());
        assertEquals("ABC-1234", response.getBody().licensePlate());
        assertEquals("LOT-001", response.getBody().lotId());
        assertEquals(LocalDateTime.of(2026, 3, 17, 10, 0), response.getBody().checkInTime());
        assertEquals(LocalDateTime.of(2026, 3, 17, 12, 0), response.getBody().checkOutTime());
        assertEquals(50.0, response.getBody().totalCost());
        assertFalse(response.getBody().isVehicleParked());
        assertFalse(response.getBody().isVehicleOverstayed());
    }

    @Test
    void checkOut_shouldHandleDifferentLicensePlates() {
        ParkingSessionCheckOutRequestDto request = new ParkingSessionCheckOutRequestDto("DEF-5678");

        Vehicle differentVehicle = new Vehicle();
        differentVehicle.setLicensePlate("DEF-5678");

        ParkingSession checkedOutSession = new ParkingSession();
        checkedOutSession.setId(3L);
        checkedOutSession.setVehicle(differentVehicle);
        checkedOutSession.setParkingLot(parkingLot);
        checkedOutSession.setCheckInTime(LocalDateTime.of(2026, 3, 17, 9, 0));
        checkedOutSession.setCheckOutTime(LocalDateTime.of(2026, 3, 17, 17, 0));
        checkedOutSession.setTotalCost(160.0);
        checkedOutSession.setIsVehicleParked(false);
        checkedOutSession.setIsVehicleOverstayed(false);

        given(parkingSessionService.checkOut("DEF-5678")).willReturn(checkedOutSession);

        ResponseEntity<ParkingSessionResponseDto> response = parkingSessionController.checkOut(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(3L, response.getBody().sessionId());
        assertEquals("DEF-5678", response.getBody().licensePlate());
        assertEquals(160.0, response.getBody().totalCost());
        assertFalse(response.getBody().isVehicleParked());
        assertFalse(response.getBody().isVehicleOverstayed());
    }

    @Test
    void checkIn_shouldHandleNullCheckOutTimeForParkedVehicles() {
        ParkingSessionCheckInRequestDto request = new ParkingSessionCheckInRequestDto("ABC-1234", "LOT-001");

        ParkingSession parkedSession = new ParkingSession();
        parkedSession.setId(1L);
        parkedSession.setVehicle(vehicle);
        parkedSession.setParkingLot(parkingLot);
        parkedSession.setCheckInTime(LocalDateTime.of(2026, 3, 17, 10, 0));
        parkedSession.setCheckOutTime(null);
        parkedSession.setTotalCost(0.0);
        parkedSession.setIsVehicleParked(true);
        parkedSession.setIsVehicleOverstayed(false);

        given(parkingSessionService.checkIn("ABC-1234", "LOT-001")).willReturn(parkedSession);

        ResponseEntity<ParkingSessionResponseDto> response = parkingSessionController.checkIn(request);

        assertNotNull(response.getBody());
        assertNull(response.getBody().checkOutTime());
        assertEquals(0.0, response.getBody().totalCost());
        assertTrue(response.getBody().isVehicleParked());
        assertFalse(response.getBody().isVehicleOverstayed());
    }

    @Test
    void getAllSessions_shouldReturnListOfSessions() {
        List<ParkingSession> sessions = List.of(parkingSession);
        given(parkingSessionService.getAllSessions()).willReturn(sessions);

        ResponseEntity<List<ParkingSessionResponseDto>> response = parkingSessionController.getAllSessions();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals(1L, response.getBody().get(0).sessionId());
    }

    @Test
    void getSessionsByLicensePlate_shouldReturnListOfSessions() {
        List<ParkingSession> sessions = List.of(parkingSession);
        given(parkingSessionService.getSessionsByLicensePlate("ABC-1234")).willReturn(sessions);

        ResponseEntity<List<ParkingSessionResponseDto>> response = parkingSessionController.getSessionsByLicensePlate("ABC-1234");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals("ABC-1234", response.getBody().get(0).licensePlate());
    }

    @Test
    void getSessionsByLotId_shouldReturnListOfSessions() {
        List<ParkingSession> sessions = List.of(parkingSession);
        given(parkingSessionService.getSessionsByLotId("LOT-001")).willReturn(sessions);

        ResponseEntity<List<ParkingSessionResponseDto>> response = parkingSessionController.getSessionsByLotId("LOT-001");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals("LOT-001", response.getBody().get(0).lotId());
    }
}
