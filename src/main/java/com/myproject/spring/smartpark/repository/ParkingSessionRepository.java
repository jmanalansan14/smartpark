package com.myproject.spring.smartpark.repository;

import com.myproject.spring.smartpark.entity.ParkingSession;
import com.myproject.spring.smartpark.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingSessionRepository extends JpaRepository<ParkingSession, Long> {
    Optional<ParkingSession> findByVehicleAndIsVehicleParkedTrue(Vehicle vehicle);

    List<ParkingSession> findByIsVehicleParkedTrueAndIsVehicleOverstayedFalse();

    List<ParkingSession> findByVehicle_LicensePlate(String licensePlate);

    List<ParkingSession> findByParkingLot_LotId(String lotId);
}
