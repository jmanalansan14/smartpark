package com.myproject.spring.smartpark.controller;

import com.myproject.spring.smartpark.dto.request.ParkingSessionCheckInRequestDto;
import com.myproject.spring.smartpark.dto.request.ParkingSessionCheckOutRequestDto;
import com.myproject.spring.smartpark.dto.response.ParkingSessionResponseDto;
import com.myproject.spring.smartpark.service.ParkingSessionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/parking-session")
@RequiredArgsConstructor
@Tag(name = "Parking Session", description = "Manage parking sessions of the vehicle")
public class ParkingSessionController {
    private final ParkingSessionService parkingSessionService;

    @Operation(summary = "Create check-in session of the vehicle into the parking lot")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Vehicle checked in"),
            @ApiResponse(responseCode = "400", description = "Parking lot is full or invalid input"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found"),
            @ApiResponse(responseCode = "409", description = "Vehicle already parked")
    })
    @PostMapping("/check-in")
    public ResponseEntity<ParkingSessionResponseDto> checkIn(@Valid @RequestBody ParkingSessionCheckInRequestDto request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ParkingSessionResponseDto.fromEntity(parkingSessionService.checkIn(request.licensePlate(), request.lotId())));
    }

    @Operation(summary = "Create check-out session of the vehicle into the parking lot")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Vehicle checked out"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found"),
            @ApiResponse(responseCode = "409", description = "Vehicle is not currently parked")
    })
    @PostMapping("/check-out")
    public ResponseEntity<ParkingSessionResponseDto> checkOut(@Valid @RequestBody ParkingSessionCheckOutRequestDto request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ParkingSessionResponseDto.fromEntity(parkingSessionService.checkOut(request.licensePlate())));
    }

    @Operation(summary = "Get all parking sessions")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "List of all parking sessions")
    })
    @GetMapping
    public ResponseEntity<List<ParkingSessionResponseDto>> getAllSessions() {
        List<ParkingSessionResponseDto> sessions = parkingSessionService.getAllSessions().stream()
                .map(ParkingSessionResponseDto::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(sessions);
    }

    @Operation(summary = "Get parking sessions by license plate")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "List of parking sessions for the vehicle"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @GetMapping("/vehicle/{licensePlate}")
    public ResponseEntity<List<ParkingSessionResponseDto>> getSessionsByLicensePlate(@PathVariable String licensePlate) {
        List<ParkingSessionResponseDto> sessions = parkingSessionService.getSessionsByLicensePlate(licensePlate).stream()
                .map(ParkingSessionResponseDto::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(sessions);
    }

    @Operation(summary = "Get parking sessions by lot id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "List of parking sessions for the lot"),
            @ApiResponse(responseCode = "404", description = "Parking lot not found")
    })
    @GetMapping("/lot/{lotId}")
    public ResponseEntity<List<ParkingSessionResponseDto>> getSessionsByLotId(@PathVariable String lotId) {
        List<ParkingSessionResponseDto> sessions = parkingSessionService.getSessionsByLotId(lotId).stream()
                .map(ParkingSessionResponseDto::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(sessions);
    }
}
