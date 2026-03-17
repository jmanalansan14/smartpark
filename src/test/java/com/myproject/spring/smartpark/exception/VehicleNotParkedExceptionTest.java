package com.myproject.spring.smartpark.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehicleNotParkedExceptionTest {

    @Test
    void constructor_shouldCreateExceptionWithMessage() {
        String message = "Vehicle is not parked";

        VehicleNotParkedException exception = new VehicleNotParkedException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void constructor_shouldHandleNullMessage() {
        VehicleNotParkedException exception = new VehicleNotParkedException(null);

        assertNotNull(exception);
        assertNull(exception.getMessage());
    }

    @Test
    void constructor_shouldHandleEmptyMessage() {
        String message = "";

        VehicleNotParkedException exception = new VehicleNotParkedException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleLongMessage() {
        String message = "The vehicle with license plate ABC-123 is not currently parked in any parking lot and cannot be checked out.";

        VehicleNotParkedException exception = new VehicleNotParkedException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleSpecialCharactersInMessage() {
        String message = "Vehicle 'XYZ-789' is not parked! Please check-in first.";

        VehicleNotParkedException exception = new VehicleNotParkedException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }
}
