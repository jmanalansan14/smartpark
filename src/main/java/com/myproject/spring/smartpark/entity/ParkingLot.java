package com.myproject.spring.smartpark.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class ParkingLot {
    @Id
    @Column(length = 50)
    @NotNull
    @NotBlank
    private String lotId;

    @Version
    private Long version;

    @NotNull
    @NotBlank
    private String location;

    @Min(1)
    private int capacity;

    @Min(0)
    private int occupiedSpaces;

    @Positive
    private double costPerMinute;
}
