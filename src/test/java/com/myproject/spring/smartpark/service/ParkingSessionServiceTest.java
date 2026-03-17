package com.myproject.spring.smartpark.service;

import com.myproject.spring.smartpark.entity.ParkingLot;
import com.myproject.spring.smartpark.entity.ParkingSession;
import com.myproject.spring.smartpark.entity.Vehicle;
import com.myproject.spring.smartpark.exception.ParkingLotFullException;
import com.myproject.spring.smartpark.exception.VehicleAlreadyParkedException;
import com.myproject.spring.smartpark.exception.VehicleNotParkedException;
import com.myproject.spring.smartpark.repository.ParkingSessionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ParkingSessionServiceTest {

    @Mock
    private ParkingSessionRepository parkingSessionRepository;

    @Mock
    private ParkingLotService parkingLotService;

    @Mock
    private VehicleService vehicleService;

    @InjectMocks
    private ParkingSessionService parkingSessionService;

    private Vehicle vehicle;
    private ParkingLot lot;

    @BeforeEach
    void setup() {
        vehicle = new Vehicle();
        vehicle.setLicensePlate("ABC-123");

        lot = new ParkingLot();
        lot.setLotId("LOT-1");
        lot.setCapacity(10);
        lot.setOccupiedSpaces(10);
        lot.setCostPerMinute(2.0);
    }

    @Test
    void checkIn_shouldThrowException_whenVehicleAlreadyParked() {
        given(vehicleService.getVehicle("ABC-123")).willReturn(vehicle);
        given(parkingLotService.getLot("LOT-1")).willReturn(lot);
        given(parkingSessionRepository.findByVehicleAndIsVehicleParkedTrue(vehicle))
                .willReturn(Optional.of(new ParkingSession()));

        assertThrows(VehicleAlreadyParkedException.class, () ->
                parkingSessionService.checkIn("ABC-123", "LOT-1")
        );
    }

    @Test
    void checkIn_shouldThrowException_whenParkingLotIsFull() {
        given(vehicleService.getVehicle("ABC-123")).willReturn(vehicle);
        given(parkingLotService.getLot("LOT-1")).willReturn(lot);
        given(parkingSessionRepository.findByVehicleAndIsVehicleParkedTrue(vehicle))
                .willReturn(Optional.empty());

        assertThrows(ParkingLotFullException.class, () ->
                parkingSessionService.checkIn("ABC-123", "LOT-1")
        );
    }

    @Test
    void checkIn_shouldCreateSessionSuccessfully() {
        lot.setOccupiedSpaces(9);

        given(vehicleService.getVehicle("ABC-123")).willReturn(vehicle);
        given(parkingLotService.getLot("LOT-1")).willReturn(lot);

        ParkingSession savedSession = new ParkingSession();
        savedSession.setId(1L);

        given(parkingSessionRepository.findByVehicleAndIsVehicleParkedTrue(vehicle))
                .willReturn(Optional.empty());
        given(parkingSessionRepository.save(any(ParkingSession.class)))
                .willReturn(savedSession);

        ParkingSession result = parkingSessionService.checkIn("ABC-123", "LOT-1");

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(parkingLotService).incrementOccupiedSpaces(lot);
    }

    @Test
    void checkOut_shouldThrowException_whenVehicleNotParked() {
        given(vehicleService.getVehicle("ABC-123")).willReturn(vehicle);
        given(parkingSessionRepository.findByVehicleAndIsVehicleParkedTrue(vehicle))
                .willReturn(Optional.empty());

        assertThrows(VehicleNotParkedException.class, () ->
                parkingSessionService.checkOut("ABC-123")
        );

    }

    @Test
    void checkOut_shouldCalculateCostAndCloseSession() {
        ParkingSession session = new ParkingSession();
        session.setVehicle(vehicle);
        session.setParkingLot(lot);
        session.setCheckInTime(LocalDateTime.now().minusMinutes(30));
        session.setIsVehicleParked(true);

        given(vehicleService.getVehicle("ABC-123")).willReturn(vehicle);
        given(parkingSessionRepository.findByVehicleAndIsVehicleParkedTrue(vehicle))
                .willReturn(Optional.of(session));
        given(parkingSessionRepository.save(session)).willReturn(session);

        ParkingSession result = parkingSessionService.checkOut("ABC-123");

        assertFalse(result.getIsVehicleParked());
        assertNotNull(result.getCheckOutTime());
        assertEquals(60.0, result.getTotalCost()); // 30 mins * 2.0
        verify(parkingLotService).decrementOccupiedSpaces(lot);
    }

    @Test
    void getAllSessions_shouldReturnAllSessions() {
        List<ParkingSession> sessions = List.of(new ParkingSession(), new ParkingSession());
        given(parkingSessionRepository.findAll()).willReturn(sessions);

        List<ParkingSession> result = parkingSessionService.getAllSessions();

        assertEquals(2, result.size());
        verify(parkingSessionRepository).findAll();
    }

    @Test
    void getSessionsByLicensePlate_shouldReturnSessions_whenVehicleExists() {
        List<ParkingSession> sessions = List.of(new ParkingSession());
        given(vehicleService.getVehicle("ABC-123")).willReturn(vehicle);
        given(parkingSessionRepository.findByVehicle_LicensePlate("ABC-123")).willReturn(sessions);

        List<ParkingSession> result = parkingSessionService.getSessionsByLicensePlate("ABC-123");

        assertEquals(1, result.size());
        verify(vehicleService).getVehicle("ABC-123");
        verify(parkingSessionRepository).findByVehicle_LicensePlate("ABC-123");
    }

    @Test
    void getSessionsByLotId_shouldReturnSessions_whenLotExists() {
        List<ParkingSession> sessions = List.of(new ParkingSession());
        given(parkingLotService.getLot("LOT-1")).willReturn(lot);
        given(parkingSessionRepository.findByParkingLot_LotId("LOT-1")).willReturn(sessions);

        List<ParkingSession> result = parkingSessionService.getSessionsByLotId("LOT-1");

        assertEquals(1, result.size());
        verify(parkingLotService).getLot("LOT-1");
        verify(parkingSessionRepository).findByParkingLot_LotId("LOT-1");
    }
}
