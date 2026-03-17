package com.myproject.spring.smartpark.dto.response;

import com.myproject.spring.smartpark.entity.ParkingSession;

import java.time.LocalDateTime;

public record ParkingSessionResponseDto(
        Long sessionId,
        String licensePlate,
        String lotId,
        LocalDateTime checkInTime,
        LocalDateTime checkOutTime,
        Double totalCost,
        boolean isVehicleParked,
        boolean isVehicleOverstayed
) {
    public static ParkingSessionResponseDto fromEntity(ParkingSession session) {
        return new ParkingSessionResponseDto(
                session.getId(),
                session.getVehicle().getLicensePlate(),
                session.getParkingLot().getLotId(),
                session.getCheckInTime(),
                session.getCheckOutTime(),
                session.getTotalCost(),
                session.getIsVehicleParked(),
                session.getIsVehicleOverstayed()
        );
    }
}
