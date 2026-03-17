package com.myproject.spring.smartpark.dto.response;

import com.myproject.spring.smartpark.entity.Vehicle;
import com.myproject.spring.smartpark.enums.VehicleType;

public record VehicleResponseDto(
        String licensePlate,
        VehicleType type,
        String ownerName

) {
    public static VehicleResponseDto fromEntity(Vehicle vehicle) {
        return new VehicleResponseDto(
                vehicle.getLicensePlate(),
                vehicle.getType(),
                vehicle.getOwnerName()
        );
    }
}
