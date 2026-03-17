package com.myproject.spring.smartpark.exception;

public class ParkingLotCapacityLessThanOccupiedSpacesException extends RuntimeException {
    public ParkingLotCapacityLessThanOccupiedSpacesException(String message) {
        super(message);
    }
}
