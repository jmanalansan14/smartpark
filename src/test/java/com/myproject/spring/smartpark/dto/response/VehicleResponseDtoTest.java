package com.myproject.spring.smartpark.dto.response;

import com.myproject.spring.smartpark.entity.Vehicle;
import com.myproject.spring.smartpark.enums.VehicleType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class VehicleResponseDtoTest {
    @Test
    void testVehicleResponseDto() {
        String licensePlate = "ABC-1234";
        VehicleType type = VehicleType.CAR;
        String ownerName = "Juan Dela Cruz";

        VehicleResponseDto dto = new VehicleResponseDto(licensePlate, type, ownerName);

        assertEquals(licensePlate, dto.licensePlate());
        assertEquals(type, dto.type());
        assertEquals(ownerName, dto.ownerName());
    }

    @Test
    void testVehicleResponseDtoFromEntity() {
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("ABC-1234");
        vehicle.setType(VehicleType.CAR);
        vehicle.setOwnerName("Juan Dela Cruz");

        VehicleResponseDto dto = VehicleResponseDto.fromEntity(vehicle);

        assertNotNull(dto);
        assertEquals("ABC-1234", dto.licensePlate());
        assertEquals(VehicleType.CAR, dto.type());
        assertEquals("Juan Dela Cruz", dto.ownerName());
    }

    @Test
    void testVehicleResponseDtoFromEntityDifferentVehicleTypes() {
        // Test with MOTORCYCLE
        Vehicle motorcycle = new Vehicle();
        motorcycle.setLicensePlate("BIKE-001");
        motorcycle.setType(VehicleType.MOTORCYCLE);
        motorcycle.setOwnerName("Jane Doe");

        VehicleResponseDto dtoMotorcycle = VehicleResponseDto.fromEntity(motorcycle);
        assertEquals(VehicleType.MOTORCYCLE, dtoMotorcycle.type());

        // Test with TRUCK
        Vehicle truck = new Vehicle();
        truck.setLicensePlate("TRUCK-001");
        truck.setType(VehicleType.TRUCK);
        truck.setOwnerName("Truck Owner");

        VehicleResponseDto dtoTruck = VehicleResponseDto.fromEntity(truck);
        assertEquals(VehicleType.TRUCK, dtoTruck.type());
    }
}
