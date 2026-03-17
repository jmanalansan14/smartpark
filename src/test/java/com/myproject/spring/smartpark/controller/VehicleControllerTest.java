package com.myproject.spring.smartpark.controller;

import com.myproject.spring.smartpark.dto.request.VehicleRequestDto;
import com.myproject.spring.smartpark.dto.response.VehicleResponseDto;
import com.myproject.spring.smartpark.entity.Vehicle;
import com.myproject.spring.smartpark.enums.VehicleType;
import com.myproject.spring.smartpark.service.VehicleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class VehicleControllerTest {

    @Mock
    private VehicleService vehicleService;

    @InjectMocks
    private VehicleController vehicleController;

    private Vehicle vehicle;
    private VehicleRequestDto requestDto;

    @BeforeEach
    void setup() {
        vehicle = new Vehicle();
        vehicle.setLicensePlate("ABC-1234");
        vehicle.setType(VehicleType.CAR);
        vehicle.setOwnerName("Juan Dela Cruz");

        requestDto = new VehicleRequestDto("ABC-1234", VehicleType.CAR, "Juan Dela Cruz");
    }

    @Test
    void registerVehicle_shouldReturnCreatedVehicle() {
        given(vehicleService.registerVehicle(requestDto.toEntity())).willReturn(vehicle);

        ResponseEntity<VehicleResponseDto> response = vehicleController.registerVehicle(requestDto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("ABC-1234", response.getBody().licensePlate());
        assertEquals(VehicleType.CAR, response.getBody().type());
        assertEquals("Juan Dela Cruz", response.getBody().ownerName());
    }

    @Test
    void registerVehicle_shouldHandleDifferentVehicleTypes() {
        // Test with MOTORCYCLE
        VehicleRequestDto motorcycleRequest = new VehicleRequestDto("BIKE-001", VehicleType.MOTORCYCLE, "Maria Clara");
        Vehicle motorcycle = new Vehicle();
        motorcycle.setLicensePlate("BIKE-001");
        motorcycle.setType(VehicleType.MOTORCYCLE);
        motorcycle.setOwnerName("Maria Clara");

        given(vehicleService.registerVehicle(motorcycleRequest.toEntity())).willReturn(motorcycle);

        ResponseEntity<VehicleResponseDto> response = vehicleController.registerVehicle(motorcycleRequest);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("BIKE-001", response.getBody().licensePlate());
        assertEquals(VehicleType.MOTORCYCLE, response.getBody().type());
        assertEquals("Maria Clara", response.getBody().ownerName());

        // Test with TRUCK
        VehicleRequestDto truckRequest = new VehicleRequestDto("TRUCK-001", VehicleType.TRUCK, "Truck Owner");
        Vehicle truck = new Vehicle();
        truck.setLicensePlate("TRUCK-001");
        truck.setType(VehicleType.TRUCK);
        truck.setOwnerName("Truck Owner");

        given(vehicleService.registerVehicle(truckRequest.toEntity())).willReturn(truck);

        ResponseEntity<VehicleResponseDto> truckResponse = vehicleController.registerVehicle(truckRequest);

        assertEquals(HttpStatus.CREATED, truckResponse.getStatusCode());
        assertNotNull(truckResponse.getBody());
        assertEquals("TRUCK-001", truckResponse.getBody().licensePlate());
        assertEquals(VehicleType.TRUCK, truckResponse.getBody().type());
        assertEquals("Truck Owner", truckResponse.getBody().ownerName());
    }

    @Test
    void updateVehicle_shouldReturnUpdatedVehicle() {
        Vehicle updatedVehicle = new Vehicle();
        updatedVehicle.setLicensePlate("ABC-1234");
        updatedVehicle.setType(VehicleType.CAR);
        updatedVehicle.setOwnerName("Updated Name");

        given(vehicleService.updateVehicle("ABC-1234", requestDto.toEntity())).willReturn(updatedVehicle);

        ResponseEntity<VehicleResponseDto> response = vehicleController.updateVehicle("ABC-1234", requestDto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("ABC-1234", response.getBody().licensePlate());
        assertEquals(VehicleType.CAR, response.getBody().type());
        assertEquals("Updated Name", response.getBody().ownerName());
    }

    @Test
    void updateVehicle_shouldHandleDifferentLicensePlates() {
        VehicleRequestDto updateRequest = new VehicleRequestDto("XYZ-7890", VehicleType.MOTORCYCLE, "Updated Owner");

        Vehicle updatedVehicle = new Vehicle();
        updatedVehicle.setLicensePlate("XYZ-7890");
        updatedVehicle.setType(VehicleType.MOTORCYCLE);
        updatedVehicle.setOwnerName("Updated Owner");

        given(vehicleService.updateVehicle("XYZ-7890", updateRequest.toEntity())).willReturn(updatedVehicle);

        ResponseEntity<VehicleResponseDto> response = vehicleController.updateVehicle("XYZ-7890", updateRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("XYZ-7890", response.getBody().licensePlate());
        assertEquals(VehicleType.MOTORCYCLE, response.getBody().type());
        assertEquals("Updated Owner", response.getBody().ownerName());
    }

    @Test
    void getVehicle_shouldReturnVehicle() {
        given(vehicleService.getVehicle("ABC-1234")).willReturn(vehicle);

        ResponseEntity<VehicleResponseDto> response = vehicleController.getVehicle("ABC-1234");

        assertNotNull(response);
        assertNotNull(response.getBody());
        assertEquals("ABC-1234", response.getBody().licensePlate());
        assertEquals(VehicleType.CAR, response.getBody().type());
        assertEquals("Juan Dela Cruz", response.getBody().ownerName());
    }

    @Test
    void getVehicle_shouldHandleDifferentLicensePlates() {
        Vehicle differentVehicle = new Vehicle();
        differentVehicle.setLicensePlate("DEF-5678");
        differentVehicle.setType(VehicleType.TRUCK);
        differentVehicle.setOwnerName("Different Owner");

        given(vehicleService.getVehicle("DEF-5678")).willReturn(differentVehicle);

        ResponseEntity<VehicleResponseDto> response = vehicleController.getVehicle("DEF-5678");

        assertNotNull(response.getBody());
        assertEquals("DEF-5678", response.getBody().licensePlate());
        assertEquals(VehicleType.TRUCK, response.getBody().type());
        assertEquals("Different Owner", response.getBody().ownerName());
    }

    @Test
    void registerVehicle_shouldHandleEmptyOwnerName() {
        VehicleRequestDto requestWithEmptyName = new VehicleRequestDto("EMPTY-001", VehicleType.CAR, "");
        Vehicle vehicleWithEmptyName = new Vehicle();
        vehicleWithEmptyName.setLicensePlate("EMPTY-001");
        vehicleWithEmptyName.setType(VehicleType.CAR);
        vehicleWithEmptyName.setOwnerName("");

        given(vehicleService.registerVehicle(requestWithEmptyName.toEntity())).willReturn(vehicleWithEmptyName);

        ResponseEntity<VehicleResponseDto> response = vehicleController.registerVehicle(requestWithEmptyName);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("", response.getBody().ownerName());
    }
}
