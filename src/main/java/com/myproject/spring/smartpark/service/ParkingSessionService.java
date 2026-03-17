package com.myproject.spring.smartpark.service;

import com.myproject.spring.smartpark.entity.ParkingLot;
import com.myproject.spring.smartpark.entity.ParkingSession;
import com.myproject.spring.smartpark.entity.Vehicle;
import com.myproject.spring.smartpark.exception.ParkingLotFullException;
import com.myproject.spring.smartpark.exception.VehicleAlreadyParkedException;
import com.myproject.spring.smartpark.exception.VehicleNotParkedException;
import com.myproject.spring.smartpark.repository.ParkingSessionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ParkingSessionService {
    private final ParkingSessionRepository parkingSessionRepository;
    private final ParkingLotService parkingLotService;
    private final VehicleService vehicleService;

    @Transactional
    public ParkingSession checkIn(String licensePlate, String lotId) {
        Vehicle vehicle = vehicleService.getVehicle(licensePlate);
        ParkingLot parkingLot = parkingLotService.getLot(lotId);

        parkingSessionRepository.findByVehicleAndIsVehicleParkedTrue(vehicle)
                .ifPresent(s -> {
                    throw new VehicleAlreadyParkedException("Vehicle is already parked in a lot.");
                });

        if (parkingLot.getOccupiedSpaces() >= parkingLot.getCapacity()) {
            throw new ParkingLotFullException("Parking lot is full");
        }

        ParkingSession session = new ParkingSession();
        session.setVehicle(vehicle);
        session.setParkingLot(parkingLot);
        session.setCheckInTime(LocalDateTime.now());
        session.setIsVehicleParked(true);
        session.setIsVehicleOverstayed(false);

        parkingLotService.incrementOccupiedSpaces(parkingLot);

        return parkingSessionRepository.save(session);
    }

    @Transactional
    public ParkingSession checkOut(String licensePlate) {

        Vehicle vehicle = vehicleService.getVehicle(licensePlate);

        ParkingSession session = parkingSessionRepository.findByVehicleAndIsVehicleParkedTrue(vehicle)
                .orElseThrow(() -> new VehicleNotParkedException("Vehicle is not currently parked"));

        ParkingLot lot = session.getParkingLot();

        session.setCheckOutTime(LocalDateTime.now());

        long minutes = Duration.between(session.getCheckInTime(), session.getCheckOutTime()).toMinutes();
        double cost = minutes * lot.getCostPerMinute();

        session.setTotalCost(cost);
        session.setIsVehicleParked(false);

        parkingLotService.decrementOccupiedSpaces(lot);

        return parkingSessionRepository.save(session);
    }

    public List<ParkingSession> getAllSessions() {
        return parkingSessionRepository.findAll();
    }

    public List<ParkingSession> getSessionsByLicensePlate(String licensePlate) {
        vehicleService.getVehicle(licensePlate); // throws ResourceNotFoundException if not exist
        return parkingSessionRepository.findByVehicle_LicensePlate(licensePlate);
    }

    public List<ParkingSession> getSessionsByLotId(String lotId) {
        parkingLotService.getLot(lotId); // throws ResourceNotFoundException if not exist
        return parkingSessionRepository.findByParkingLot_LotId(lotId);
    }
}
