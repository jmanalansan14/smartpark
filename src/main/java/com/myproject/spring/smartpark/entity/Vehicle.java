package com.myproject.spring.smartpark.entity;

import com.myproject.spring.smartpark.enums.VehicleType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Vehicle {
    @Id
    @Pattern(regexp = "^[A-Za-z0-9-]+$", message = "License plate can only contain letters, numbers, and dashes")
    private String licensePlate;

    @Enumerated(EnumType.STRING)
    private VehicleType type;

    @NotNull
    @NotBlank
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Owner name can only contain letters and spaces")
    private String ownerName;
}
