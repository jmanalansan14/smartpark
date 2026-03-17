package com.myproject.spring.smartpark.repository;

import com.myproject.spring.smartpark.entity.Vehicle;
import com.myproject.spring.smartpark.enums.VehicleType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
class VehicleRepositoryTest {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Test
    void saveAndFindById_shouldWork() {
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("ABC-123");
        vehicle.setOwnerName("John Doe");
        vehicle.setType(VehicleType.CAR);
        vehicleRepository.save(vehicle);

        Optional<Vehicle> result = vehicleRepository.findById("ABC-123");

        assertTrue(result.isPresent());
        assertEquals("ABC-123", result.get().getLicensePlate());
    }
}
