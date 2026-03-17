package com.myproject.spring.smartpark.controller;

import com.myproject.spring.smartpark.dto.request.ParkingLotRequestDto;
import com.myproject.spring.smartpark.dto.response.ParkingLotResponseDto;
import com.myproject.spring.smartpark.entity.ParkingLot;
import com.myproject.spring.smartpark.service.ParkingLotService;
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
@RequestMapping("/parking-lots")
@RequiredArgsConstructor
@Tag(name = "Parking Lots", description = "Manage parking lots")
public class ParkingLotController {
    private final ParkingLotService parkingLotService;

    @Operation(summary = "Create a parking lot")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Parking lot created"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "409", description = "Parking lot already exists")
    })
    @PostMapping
    public ResponseEntity<ParkingLotResponseDto> createLot(@Valid @RequestBody ParkingLotRequestDto request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ParkingLotResponseDto.fromEntity(parkingLotService.createLot(request.toEntity())));
    }

    @Operation(summary = "Update the parking lot details")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Parking lot updated"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ParkingLotResponseDto> updateLot(@PathVariable String id, @Valid @RequestBody ParkingLotRequestDto request) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ParkingLotResponseDto.fromEntity(parkingLotService.updateLot(id, request.toEntity())));
    }

    @Operation(summary = "Get all parking lots")
    @GetMapping
    public List<ParkingLotResponseDto> getAllLots() {
        List<ParkingLotResponseDto> response = parkingLotService.getAllLots()
                .stream()
                .map(ParkingLotResponseDto::fromEntity)
                .toList();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response).getBody();
    }

    @Operation(summary = "Get specific parking lot by id")
    @GetMapping("/{lotId}")
    public ParkingLot getLot(@PathVariable String lotId) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(parkingLotService.getLot(lotId)).getBody();
    }
}
