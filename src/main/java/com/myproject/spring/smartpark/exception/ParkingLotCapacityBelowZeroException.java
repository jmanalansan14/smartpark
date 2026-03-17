package com.myproject.spring.smartpark.exception;

public class ParkingLotCapacityBelowZeroException extends RuntimeException {
    public ParkingLotCapacityBelowZeroException(String message) {
        super(message);
    }
}
