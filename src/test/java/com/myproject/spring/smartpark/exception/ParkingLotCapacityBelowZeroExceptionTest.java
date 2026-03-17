package com.myproject.spring.smartpark.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParkingLotCapacityBelowZeroExceptionTest {

    @Test
    void constructor_shouldCreateExceptionWithMessage() {
        String message = "Parking lot capacity cannot be below zero";

        ParkingLotCapacityBelowZeroException exception = new ParkingLotCapacityBelowZeroException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void constructor_shouldHandleNullMessage() {
        ParkingLotCapacityBelowZeroException exception = new ParkingLotCapacityBelowZeroException(null);

        assertNotNull(exception);
        assertNull(exception.getMessage());
    }

    @Test
    void constructor_shouldHandleEmptyMessage() {
        String message = "";

        ParkingLotCapacityBelowZeroException exception = new ParkingLotCapacityBelowZeroException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleLongMessage() {
        String message = "The parking lot capacity has been set to a negative value, which is not allowed. Capacity must be zero or greater.";

        ParkingLotCapacityBelowZeroException exception = new ParkingLotCapacityBelowZeroException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleSpecialCharactersInMessage() {
        String message = "Parking lot LOT-001 capacity (-5) is invalid!";

        ParkingLotCapacityBelowZeroException exception = new ParkingLotCapacityBelowZeroException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }
}
