package com.myproject.spring.smartpark.exception.handler;

import com.myproject.spring.smartpark.dto.response.ErrorResponseDto;
import com.myproject.spring.smartpark.exception.*;
import jakarta.persistence.OptimisticLockException;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class GlobalExceptionHandlerTest {

    @Mock
    private HttpServletRequest request;

    @InjectMocks
    private GlobalExceptionHandler globalExceptionHandler;

    @BeforeEach
    void setup() {
        given(request.getRequestURI()).willReturn("/api/parking-lots");
    }

    @Test
    void handleNotFound_shouldReturnNotFoundStatus() {
        ResourceNotFoundException ex = new ResourceNotFoundException("Parking lot not found");

        ResponseEntity<ErrorResponseDto> response = globalExceptionHandler.handleNotFound(ex, request);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(404, response.getBody().status());
        assertEquals("Not Found", response.getBody().error());
        assertEquals("Parking lot not found", response.getBody().message());
    }

    @Test
    void handleLotNotFound_shouldReturnNotFoundStatus() {
        ParkingLotNotFoundException ex = new ParkingLotNotFoundException("LOT-001 not found");

        ResponseEntity<ErrorResponseDto> response = globalExceptionHandler.handleLotNotFound(ex, request);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(404, response.getBody().status());
        assertEquals("LOT-001 not found", response.getBody().message());
    }

    @Test
    void handleLotFull_shouldReturnBadRequestStatus() {
        ParkingLotFullException ex = new ParkingLotFullException("Parking lot is full");

        ResponseEntity<ErrorResponseDto> response = globalExceptionHandler.handleLotFull(ex, request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, response.getBody().status());
        assertEquals("Bad Request", response.getBody().error());
        assertEquals("Parking lot is full", response.getBody().message());
    }

    @Test
    void handleOccupiedSpacesBelowZero_shouldReturnBadRequestStatus() {
        ParkingLotOccupiedSpacesBelowZeroException ex = new ParkingLotOccupiedSpacesBelowZeroException("Occupied spaces cannot go below zero");

        ResponseEntity<ErrorResponseDto> response = globalExceptionHandler.handleOccupiedSpacesBelowZero(ex, request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, response.getBody().status());
        assertEquals("Occupied spaces cannot go below zero", response.getBody().message());
    }

    @Test
    void handleCapacityLessThanOccupiedSpaces_shouldReturnBadRequestStatus() {
        ParkingLotCapacityLessThanOccupiedSpacesException ex = new ParkingLotCapacityLessThanOccupiedSpacesException("Capacity cannot be less than occupied spaces");

        ResponseEntity<ErrorResponseDto> response = globalExceptionHandler.handleCapacityLessThanOccupiedSpaces(ex, request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, response.getBody().status());
        assertEquals("Capacity cannot be less than occupied spaces", response.getBody().message());
    }

    @Test
    void handleCapacityBelowZero_shouldReturnBadRequestStatus() {
        ParkingLotCapacityBelowZeroException ex = new ParkingLotCapacityBelowZeroException("Capacity cannot be zero or below");

        ResponseEntity<ErrorResponseDto> response = globalExceptionHandler.handleCapacityBelowZero(ex, request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, response.getBody().status());
        assertEquals("Capacity cannot be zero or below", response.getBody().message());
    }

    @Test
    void handleAlreadyParked_shouldReturnConflictStatus() {
        VehicleAlreadyParkedException ex = new VehicleAlreadyParkedException("Vehicle is already parked");

        ResponseEntity<ErrorResponseDto> response = globalExceptionHandler.handleAlreadyParked(ex, request);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals(409, response.getBody().status());
        assertEquals("Conflict", response.getBody().error());
        assertEquals("Vehicle is already parked", response.getBody().message());
    }

    @Test
    void handleNotParked_shouldReturnBadRequestStatus() {
        VehicleNotParkedException ex = new VehicleNotParkedException("Vehicle is not parked");

        ResponseEntity<ErrorResponseDto> response = globalExceptionHandler.handleNotParked(ex, request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, response.getBody().status());
        assertEquals("Vehicle is not parked", response.getBody().message());
    }

    @Test
    void handleGeneric_shouldReturnInternalServerErrorStatus() {
        Exception ex = new Exception("Some unexpected error");

        ResponseEntity<ErrorResponseDto> response = globalExceptionHandler.handleGeneric(ex, request);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals(500, response.getBody().status());
        assertEquals("Internal Server Error", response.getBody().error());
        assertEquals("Something went wrong", response.getBody().message());
    }

    @Test
    void handleOptimisticLock_shouldReturnConflictStatus() {
        OptimisticLockException ex = new OptimisticLockException("Concurrent modification");

        ResponseEntity<ErrorResponseDto> response = globalExceptionHandler.handleOptimisticLock(ex, request);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals(409, response.getBody().status());
        assertEquals("Conflict", response.getBody().error());
        assertEquals("Concurrent update detected. Please retry the operation.", response.getBody().message());
    }

    @Test
    void errorResponse_shouldContainCorrectTimestamp() {
        ResourceNotFoundException ex = new ResourceNotFoundException("Test error");

        ResponseEntity<ErrorResponseDto> response = globalExceptionHandler.handleNotFound(ex, request);

        assertNotNull(response.getBody());
        assertNotNull(response.getBody().dateTimestamp());
    }

    @Test
    void errorResponse_shouldContainRequestPath() {
        given(request.getRequestURI()).willReturn("/api/vehicles/ABC-123");
        ResourceNotFoundException ex = new ResourceNotFoundException("Vehicle not found");

        ResponseEntity<ErrorResponseDto> response = globalExceptionHandler.handleNotFound(ex, request);

        assertNotNull(response.getBody());
        assertEquals("/api/vehicles/ABC-123", response.getBody().path());
    }

    @Test
    void handleInvalidCredentials_shouldReturnUnauthorizedStatus() {
        InvalidCredentialsException ex = new InvalidCredentialsException("Invalid username or password");

        ResponseEntity<ErrorResponseDto> response = globalExceptionHandler.handleInvalidCredentials(ex, request);

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals(401, response.getBody().status());
        assertEquals("Unauthorized", response.getBody().error());
        assertEquals("Invalid username or password", response.getBody().message());
    }
}
