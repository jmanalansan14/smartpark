package com.myproject.spring.smartpark.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VehicleTypeTest {

    @Test
    void vehicleType_shouldHaveCorrectValues() {
        assertEquals(3, VehicleType.values().length);
        assertEquals(VehicleType.CAR, VehicleType.valueOf("CAR"));
        assertEquals(VehicleType.MOTORCYCLE, VehicleType.valueOf("MOTORCYCLE"));
        assertEquals(VehicleType.TRUCK, VehicleType.valueOf("TRUCK"));
    }
}
