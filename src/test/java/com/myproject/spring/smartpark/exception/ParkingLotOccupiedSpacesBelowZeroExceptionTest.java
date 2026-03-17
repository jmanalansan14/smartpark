package com.myproject.spring.smartpark.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParkingLotOccupiedSpacesBelowZeroExceptionTest {

    @Test
    void constructor_shouldCreateExceptionWithMessage() {
        String message = "Parking lot occupied spaces cannot be below zero";

        ParkingLotOccupiedSpacesBelowZeroException exception = new ParkingLotOccupiedSpacesBelowZeroException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void constructor_shouldHandleNullMessage() {
        ParkingLotOccupiedSpacesBelowZeroException exception = new ParkingLotOccupiedSpacesBelowZeroException(null);

        assertNotNull(exception);
        assertNull(exception.getMessage());
    }

    @Test
    void constructor_shouldHandleEmptyMessage() {
        String message = "";

        ParkingLotOccupiedSpacesBelowZeroException exception = new ParkingLotOccupiedSpacesBelowZeroException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleLongMessage() {
        String message = "The parking lot occupied spaces have been set to a negative value, which is not allowed. Occupied spaces must be zero or greater.";

        ParkingLotOccupiedSpacesBelowZeroException exception = new ParkingLotOccupiedSpacesBelowZeroException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleSpecialCharactersInMessage() {
        String message = "Parking lot LOT-001 occupied spaces (-3) is invalid!";

        ParkingLotOccupiedSpacesBelowZeroException exception = new ParkingLotOccupiedSpacesBelowZeroException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }
}
