package com.myproject.spring.smartpark.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class ParkingSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long version;

    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    @ManyToOne
    @JoinColumn(name = "lot_id")
    private ParkingLot parkingLot;

    private LocalDateTime checkInTime;

    private LocalDateTime checkOutTime;

    private Double totalCost;

    private Boolean isVehicleParked; // true = currently parked

    private Boolean isVehicleOverstayed;
}
