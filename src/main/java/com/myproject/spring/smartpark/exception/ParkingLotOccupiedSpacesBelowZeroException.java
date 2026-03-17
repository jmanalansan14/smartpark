package com.myproject.spring.smartpark.exception;

public class ParkingLotOccupiedSpacesBelowZeroException extends RuntimeException {
    public ParkingLotOccupiedSpacesBelowZeroException(String message) {
        super(message);
    }
}
