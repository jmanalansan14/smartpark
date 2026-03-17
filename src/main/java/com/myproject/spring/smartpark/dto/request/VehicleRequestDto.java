package com.myproject.spring.smartpark.dto.request;

import com.myproject.spring.smartpark.entity.Vehicle;
import com.myproject.spring.smartpark.enums.VehicleType;
import io.swagger.v3.oas.annotations.media.Schema;

public record VehicleRequestDto(
        @Schema(example = "ABC-1234")
        String licensePlate,

        @Schema(example = "CAR")
        VehicleType type,

        @Schema(example = "Juan Dela Cruz")
        String ownerName

) {
    public Vehicle toEntity() {
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate(licensePlate);
        vehicle.setType(type);
        vehicle.setOwnerName(ownerName);
        return vehicle;
    }
}
