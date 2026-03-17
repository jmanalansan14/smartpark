package com.myproject.spring.smartpark.dto.response;

import com.myproject.spring.smartpark.entity.ParkingLot;

public record ParkingLotResponseDto(
        String lotId,
        String location,
        int capacity,
        int occupiedSpaces,
        double costPerMinute
) {
    public static ParkingLotResponseDto fromEntity(ParkingLot lot) {
        return new ParkingLotResponseDto(
                lot.getLotId(),
                lot.getLocation(),
                lot.getCapacity(),
                lot.getOccupiedSpaces(),
                lot.getCostPerMinute()
        );
    }
}
