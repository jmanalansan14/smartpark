package com.myproject.spring.smartpark.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParkingLotCapacityLessThanOccupiedSpacesExceptionTest {

    @Test
    void constructor_shouldCreateExceptionWithMessage() {
        String message = "Parking lot capacity cannot be less than occupied spaces";

        ParkingLotCapacityLessThanOccupiedSpacesException exception = new ParkingLotCapacityLessThanOccupiedSpacesException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void constructor_shouldHandleNullMessage() {
        ParkingLotCapacityLessThanOccupiedSpacesException exception = new ParkingLotCapacityLessThanOccupiedSpacesException(null);

        assertNotNull(exception);
        assertNull(exception.getMessage());
    }

    @Test
    void constructor_shouldHandleEmptyMessage() {
        String message = "";

        ParkingLotCapacityLessThanOccupiedSpacesException exception = new ParkingLotCapacityLessThanOccupiedSpacesException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleLongMessage() {
        String message = "The parking lot capacity (50) cannot be set to a value less than the current occupied spaces (75). This would create an invalid state.";

        ParkingLotCapacityLessThanOccupiedSpacesException exception = new ParkingLotCapacityLessThanOccupiedSpacesException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldHandleSpecialCharactersInMessage() {
        String message = "Parking lot LOT-001: capacity (50) < occupied spaces (75)!";

        ParkingLotCapacityLessThanOccupiedSpacesException exception = new ParkingLotCapacityLessThanOccupiedSpacesException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
    }
}
