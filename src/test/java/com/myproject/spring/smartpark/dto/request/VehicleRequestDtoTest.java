package com.myproject.spring.smartpark.dto.request;

import com.myproject.spring.smartpark.dto.response.VehicleResponseDto;
import com.myproject.spring.smartpark.entity.Vehicle;
import com.myproject.spring.smartpark.enums.VehicleType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class VehicleRequestDtoTest {
    @Test
    void testVehicleRequestDto() {
        String licensePlate = "ABC-1234";
        VehicleType type = VehicleType.CAR;
        String ownerName = "Juan Dela Cruz";

        VehicleRequestDto dto = new VehicleRequestDto(licensePlate, VehicleType.CAR, ownerName);

        assertEquals(licensePlate, dto.toEntity().getLicensePlate());
        assertEquals(type, dto.toEntity().getType());
        assertEquals(ownerName, dto.toEntity().getOwnerName());
    }

    @Test
    void testVehicleRequestDtoToEntity() {
        String licensePlate = "ABC-1234";
        VehicleType type = VehicleType.CAR;
        String ownerName = "Juan Dela Cruz";

        VehicleRequestDto dto = new VehicleRequestDto(licensePlate, VehicleType.CAR, ownerName);
        Vehicle vehicle = dto.toEntity();

        assertNotNull(vehicle);
        assertEquals(licensePlate, vehicle.getLicensePlate());
        assertEquals(type, vehicle.getType());
        assertEquals(ownerName, vehicle.getOwnerName());
    }

    @Test
    void testVehicleRequestDtoToEntityDifferentTypes() {
        // Test with MOTORCYCLE
        VehicleRequestDto dtoMotorcycle = new VehicleRequestDto("BIKE-001", VehicleType.MOTORCYCLE, "Maria Clara");
        Vehicle vehicleMotorcycle = dtoMotorcycle.toEntity();

        assertEquals(VehicleType.MOTORCYCLE, vehicleMotorcycle.getType());

        // Test with TRUCK
        VehicleRequestDto dtoTruck = new VehicleRequestDto("TRUCK-001", VehicleType.TRUCK, "Truck Owner");
        Vehicle vehicleTruck = dtoTruck.toEntity();

        assertEquals(VehicleType.TRUCK, vehicleTruck.getType());
    }

    @Test
    void testVehicleRequestDtoToEntityToResponseDto() {
        VehicleRequestDto requestDto = new VehicleRequestDto("ABC-1234", VehicleType.CAR, "Juan Dela Cruz");
        Vehicle vehicle = requestDto.toEntity();
        VehicleResponseDto responseDto = VehicleResponseDto.fromEntity(vehicle);

        assertEquals(requestDto.toEntity().getLicensePlate(), responseDto.licensePlate());
        assertEquals(requestDto.toEntity().getType(), responseDto.type());
        assertEquals(requestDto.toEntity().getOwnerName(), responseDto.ownerName());
    }
}
