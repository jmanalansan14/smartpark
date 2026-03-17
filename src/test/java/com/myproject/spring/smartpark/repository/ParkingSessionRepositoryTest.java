package com.myproject.spring.smartpark.repository;

import com.myproject.spring.smartpark.entity.ParkingLot;
import com.myproject.spring.smartpark.entity.ParkingSession;
import com.myproject.spring.smartpark.entity.Vehicle;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
class ParkingSessionRepositoryTest {

    @Autowired
    private ParkingSessionRepository sessionRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private ParkingLotRepository lotRepository;

    @Test
    void findByVehicleAndIsVehicleParkedTrue_shouldReturnActiveSession() {
        Vehicle v = new Vehicle();
        v.setLicensePlate("ABC-123");
        v.setOwnerName("Juan Dela Cruz");
        vehicleRepository.save(v);

        ParkingLot lot = new ParkingLot();
        lot.setLotId("LOT-1");
        lot.setLocation("Test Location");
        lot.setCapacity(10);
        lot.setOccupiedSpaces(1);
        lot.setCostPerMinute(2.0);
        lotRepository.save(lot);

        ParkingSession session = new ParkingSession();
        session.setVehicle(v);
        session.setParkingLot(lot);
        session.setCheckInTime(LocalDateTime.now());
        session.setIsVehicleParked(true);
        sessionRepository.save(session);

        Optional<ParkingSession> result =
                sessionRepository.findByVehicleAndIsVehicleParkedTrue(v);

        assertTrue(result.isPresent());
    }

    @Test
    void findByVehicle_LicensePlate_shouldReturnSessions() {
        Vehicle v = new Vehicle();
        v.setLicensePlate("ABC-123");
        v.setOwnerName("Juan Dela Cruz");
        vehicleRepository.save(v);

        ParkingLot lot = new ParkingLot();
        lot.setLotId("LOT-1");
        lot.setLocation("Test Location");
        lot.setCapacity(10);
        lot.setOccupiedSpaces(1);
        lot.setCostPerMinute(2.0);
        lotRepository.save(lot);

        ParkingSession session = new ParkingSession();
        session.setVehicle(v);
        session.setParkingLot(lot);
        session.setCheckInTime(LocalDateTime.now());
        session.setIsVehicleParked(true);
        sessionRepository.save(session);

        var result = sessionRepository.findByVehicle_LicensePlate("ABC-123");

        assertEquals(1, result.size());
    }

    @Test
    void findByParkingLot_LotId_shouldReturnSessions() {
        Vehicle v = new Vehicle();
        v.setLicensePlate("ABC-123");
        v.setOwnerName("Juan Dela Cruz");
        vehicleRepository.save(v);

        ParkingLot lot = new ParkingLot();
        lot.setLotId("LOT-1");
        lot.setLocation("Test Location");
        lot.setCapacity(10);
        lot.setOccupiedSpaces(1);
        lot.setCostPerMinute(2.0);
        lotRepository.save(lot);

        ParkingSession session = new ParkingSession();
        session.setVehicle(v);
        session.setParkingLot(lot);
        session.setCheckInTime(LocalDateTime.now());
        session.setIsVehicleParked(true);
        sessionRepository.save(session);

        var result = sessionRepository.findByParkingLot_LotId("LOT-1");

        assertEquals(1, result.size());
    }
}
