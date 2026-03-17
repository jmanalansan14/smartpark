package com.myproject.spring.smartpark.service;

import com.myproject.spring.smartpark.entity.ParkingLot;
import com.myproject.spring.smartpark.entity.Vehicle;
import com.myproject.spring.smartpark.exception.ResourceAlreadyExistsException;
import com.myproject.spring.smartpark.exception.ResourceNotFoundException;
import com.myproject.spring.smartpark.repository.VehicleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleService {
    private final VehicleRepository vehicleRepository;

    public List<Vehicle> getAllVehicle() {
        return vehicleRepository.findAll();
    }

    public Vehicle getVehicle(String licensePlate) {
        return vehicleRepository.findById(licensePlate).orElseThrow(()-> new ResourceNotFoundException("Vehicle not found."));
    }

    public Vehicle registerVehicle(Vehicle vehicle) {
        if(vehicleRepository.findById(vehicle.getLicensePlate()).isPresent()) {
            throw new ResourceAlreadyExistsException("Vehicle with the same license plate already exists.");
        }
        return vehicleRepository.save(vehicle);
    }

    @Transactional
    public Vehicle updateVehicle(String licensePlate, Vehicle updated) {
        Vehicle existing = getVehicle(licensePlate);

        existing.setType(updated.getType());
        existing.setOwnerName(updated.getOwnerName());

        return vehicleRepository.save(existing);
    }
}
