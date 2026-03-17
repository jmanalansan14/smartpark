package com.myproject.spring.smartpark.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParkingLotFullExceptionTest {

    @Test
    void constructor_shouldCreateExceptionWithMessage() {
        String message = "Parking lot is full";

        ParkingLotFullException exception = new ParkingLotFullException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void constructor_shouldHandleNullMessage() {
        ParkingLotFullException exception = new ParkingLotFullException(null);

        assertNotNull(exception);
        assertNull(exception.getMessage());
    }

    @Test
    void constructor_shouldHandleEmptyMessage() {
        String message = "";

        ParkingLotFullException exception = new ParkingLotFullException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleLongMessage() {
        String message = "This is a very long message describing why the parking lot is full and cannot accommodate more vehicles at this time.";

        ParkingLotFullException exception = new ParkingLotFullException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleSpecialCharactersInMessage() {
        String message = "Parking lot LOT-001 is full! Please try LOT-002 or LOT-003.";

        ParkingLotFullException exception = new ParkingLotFullException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }
}
