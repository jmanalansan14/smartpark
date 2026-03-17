package com.myproject.spring.smartpark.controller;

import com.myproject.spring.smartpark.dto.request.VehicleRequestDto;
import com.myproject.spring.smartpark.dto.response.VehicleResponseDto;
import com.myproject.spring.smartpark.service.VehicleService;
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

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
@Tag(name = "Vehicle Registration", description = "Manage vehicle registration and retrieval")
public class VehicleController {
    private final VehicleService vehicleService;

    @Operation(summary = "Register the new vehicle information")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Vehicle is registered"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "409", description = "Vehicle plate number already exists")
    })
    @PostMapping
    public ResponseEntity<VehicleResponseDto> registerVehicle(@Valid @RequestBody VehicleRequestDto request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(VehicleResponseDto.fromEntity(vehicleService.registerVehicle(request.toEntity())));
    }

    @Operation(summary = "Update the vehicle information")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehicle is updated"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PutMapping("/{plate}")
    public ResponseEntity<VehicleResponseDto> updateVehicle(@PathVariable String plate, @Valid @RequestBody VehicleRequestDto request) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(VehicleResponseDto.fromEntity(vehicleService.updateVehicle(plate, request.toEntity())));
    }


    @Operation(summary = "Retrieve the specific vehicle information by license plate")
    @GetMapping("/{licensePlate}")
    public ResponseEntity<VehicleResponseDto> getVehicle(@PathVariable String licensePlate) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(VehicleResponseDto.fromEntity(vehicleService.getVehicle(licensePlate)));
    }

    @Operation(summary = "Get all parking lots")
    @GetMapping
    public List<VehicleResponseDto> getAllVehicle() {
        List<VehicleResponseDto> response = vehicleService.getAllVehicle()
                .stream()
                .map(VehicleResponseDto::fromEntity)
                .toList();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response).getBody();
    }
}
