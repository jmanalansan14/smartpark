package com.myproject.spring.smartpark.service;

import com.myproject.spring.smartpark.entity.Vehicle;
import com.myproject.spring.smartpark.exception.ResourceNotFoundException;
import com.myproject.spring.smartpark.repository.VehicleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class VehicleServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private VehicleService vehicleService;

    private Vehicle vehicle;

    @BeforeEach
    void setup() {
        vehicle = new Vehicle();
        vehicle.setLicensePlate("ABC-123");
    }

    @Test
    void updateVehicle_shouldUpdateFields() {
        Vehicle updated = new Vehicle();
        updated.setLicensePlate("ABC-123");
        updated.setOwnerName("New Name");

        given(vehicleRepository.findById("ABC-123"))
                .willReturn(Optional.of(vehicle));
        given(vehicleRepository.save(vehicle))
                .willReturn(vehicle);

        Vehicle result = vehicleService.updateVehicle("ABC-123", updated);

        assertEquals("New Name", result.getOwnerName());
    }

    @Test
    void getVehicle_shouldReturnVehicle_whenExists() {
        given(vehicleRepository.findById("ABC-123"))
                .willReturn(Optional.of(vehicle));

        Vehicle result = vehicleService.getVehicle("ABC-123");

        assertEquals("ABC-123", result.getLicensePlate());
    }

    @Test
    void getVehicle_shouldThrowException_whenNotFound() {
        given(vehicleRepository.findById("ABC-123"))
                .willReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () ->
                vehicleService.getVehicle("ABC-123")
        );
    }

    @Test
    void registerVehicle_shouldSaveVehicle() {
        given(vehicleRepository.save(any(Vehicle.class)))
                .willReturn(vehicle);

        Vehicle result = vehicleService.registerVehicle(vehicle);

        assertEquals("ABC-123", result.getLicensePlate());
    }
}
