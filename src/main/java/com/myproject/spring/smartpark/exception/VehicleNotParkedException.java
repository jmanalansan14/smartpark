package com.myproject.spring.smartpark.exception;

public class VehicleNotParkedException extends RuntimeException {
    public VehicleNotParkedException(String message) {
        super(message);
    }
}
