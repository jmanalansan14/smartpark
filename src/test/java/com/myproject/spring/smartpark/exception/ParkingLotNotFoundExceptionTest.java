package com.myproject.spring.smartpark.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParkingLotNotFoundExceptionTest {

    @Test
    void constructor_shouldCreateExceptionWithMessage() {
        String message = "Parking lot not found";

        ParkingLotNotFoundException exception = new ParkingLotNotFoundException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void constructor_shouldHandleNullMessage() {
        ParkingLotNotFoundException exception = new ParkingLotNotFoundException(null);

        assertNotNull(exception);
        assertNull(exception.getMessage());
    }

    @Test
    void constructor_shouldHandleEmptyMessage() {
        String message = "";

        ParkingLotNotFoundException exception = new ParkingLotNotFoundException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleLongMessage() {
        String message = "The requested parking lot with ID LOT-999 could not be found in the system. Please verify the parking lot ID and try again.";

        ParkingLotNotFoundException exception = new ParkingLotNotFoundException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleSpecialCharactersInMessage() {
        String message = "Parking lot 'LOT-999' not found! Available lots: LOT-001, LOT-002.";

        ParkingLotNotFoundException exception = new ParkingLotNotFoundException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }
}
