package com.myproject.spring.smartpark.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehicleAlreadyParkedExceptionTest {

    @Test
    void constructor_shouldCreateExceptionWithMessage() {
        String message = "Vehicle is already parked";

        VehicleAlreadyParkedException exception = new VehicleAlreadyParkedException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void constructor_shouldHandleNullMessage() {
        VehicleAlreadyParkedException exception = new VehicleAlreadyParkedException(null);

        assertNotNull(exception);
        assertNull(exception.getMessage());
    }

    @Test
    void constructor_shouldHandleEmptyMessage() {
        String message = "";

        VehicleAlreadyParkedException exception = new VehicleAlreadyParkedException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleLongMessage() {
        String message = "The vehicle with license plate ABC-123 is already parked in parking lot LOT-001 and cannot be checked in again.";

        VehicleAlreadyParkedException exception = new VehicleAlreadyParkedException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleSpecialCharactersInMessage() {
        String message = "Vehicle 'XYZ-789' is already parked! Please check-out first.";

        VehicleAlreadyParkedException exception = new VehicleAlreadyParkedException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }
}
