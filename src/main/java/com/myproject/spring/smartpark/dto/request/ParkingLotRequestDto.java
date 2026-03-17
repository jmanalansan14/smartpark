package com.myproject.spring.smartpark.dto.request;

import com.myproject.spring.smartpark.entity.ParkingLot;
import io.swagger.v3.oas.annotations.media.Schema;

public record ParkingLotRequestDto(
        @Schema(example = "LOT-001")
        String lotId,

        @Schema(example = "Makati City")
        String location,

        @Schema(example = "100")
        int capacity,

        @Schema(example = "2.5")
        double costPerMinute
) {
    public ParkingLot toEntity() {
        ParkingLot lot = new ParkingLot();
        lot.setLotId(lotId);
        lot.setLocation(location);
        lot.setCapacity(capacity);
        lot.setOccupiedSpaces(0);
        lot.setCostPerMinute(costPerMinute);
        return lot;
    }
}
