package com.myproject.spring.smartpark.controller;

import com.myproject.spring.smartpark.dto.request.ParkingLotRequestDto;
import com.myproject.spring.smartpark.dto.response.ParkingLotResponseDto;
import com.myproject.spring.smartpark.entity.ParkingLot;
import com.myproject.spring.smartpark.service.ParkingLotService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class ParkingLotControllerTest {

    @Mock
    private ParkingLotService parkingLotService;

    @InjectMocks
    private ParkingLotController parkingLotController;

    private ParkingLot parkingLot;
    private ParkingLotRequestDto requestDto;

    @BeforeEach
    void setup() {
        parkingLot = new ParkingLot();
        parkingLot.setLotId("LOT-001");
        parkingLot.setLocation("Makati City");
        parkingLot.setCapacity(100);
        parkingLot.setOccupiedSpaces(50);
        parkingLot.setCostPerMinute(2.5);

        requestDto = new ParkingLotRequestDto("LOT-001", "Makati City", 100, 2.5);
    }

    @Test
    void createLot_shouldReturnCreatedParkingLot() {
        given(parkingLotService.createLot(requestDto.toEntity())).willReturn(parkingLot);

        ResponseEntity<ParkingLotResponseDto> response = parkingLotController.createLot(requestDto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("LOT-001", response.getBody().lotId());
        assertEquals("Makati City", response.getBody().location());
        assertEquals(100, response.getBody().capacity());
        assertEquals(50, response.getBody().occupiedSpaces());
        assertEquals(2.5, response.getBody().costPerMinute());
    }

    @Test
    void updateLot_shouldReturnUpdatedParkingLot() {
        ParkingLot updatedLot = new ParkingLot();
        updatedLot.setLotId("LOT-001");
        updatedLot.setLocation("Updated Location");
        updatedLot.setCapacity(150);
        updatedLot.setOccupiedSpaces(75);
        updatedLot.setCostPerMinute(3.0);

        given(parkingLotService.updateLot("LOT-001", requestDto.toEntity())).willReturn(updatedLot);

        ResponseEntity<ParkingLotResponseDto> response = parkingLotController.updateLot("LOT-001", requestDto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("LOT-001", response.getBody().lotId());
        assertEquals("Updated Location", response.getBody().location());
        assertEquals(150, response.getBody().capacity());
    }

    @Test
    void getAllLots_shouldReturnListOfParkingLots() {
        ParkingLot lot2 = new ParkingLot();
        lot2.setLotId("LOT-002");
        lot2.setLocation("BGC");
        lot2.setCapacity(75);
        lot2.setOccupiedSpaces(25);
        lot2.setCostPerMinute(3.0);

        List<ParkingLot> lots = Arrays.asList(parkingLot, lot2);
        given(parkingLotService.getAllLots()).willReturn(lots);

        List<ParkingLotResponseDto> response = parkingLotController.getAllLots();

        assertNotNull(response);
        assertEquals(2, response.size());
        assertEquals("LOT-001", response.get(0).lotId());
        assertEquals("LOT-002", response.get(1).lotId());
        assertEquals("Makati City", response.get(0).location());
        assertEquals("BGC", response.get(1).location());
    }

    @Test
    void getAllLots_shouldReturnEmptyListWhenNoLots() {
        given(parkingLotService.getAllLots()).willReturn(List.of());

        List<ParkingLotResponseDto> response = parkingLotController.getAllLots();

        assertNotNull(response);
        assertTrue(response.isEmpty());
    }

    @Test
    void getLot_shouldReturnParkingLot() {
        given(parkingLotService.getLot("LOT-001")).willReturn(parkingLot);

        ParkingLot response = parkingLotController.getLot("LOT-001");

        assertNotNull(response);
        assertEquals("LOT-001", response.getLotId());
        assertEquals("Makati City", response.getLocation());
        assertEquals(100, response.getCapacity());
        assertEquals(50, response.getOccupiedSpaces());
        assertEquals(2.5, response.getCostPerMinute());
    }

    @Test
    void getLot_shouldHandleDifferentLotIds() {
        ParkingLot differentLot = new ParkingLot();
        differentLot.setLotId("LOT-999");
        differentLot.setLocation("Mandaluyong City");
        differentLot.setCapacity(200);
        differentLot.setOccupiedSpaces(100);
        differentLot.setCostPerMinute(4.0);

        given(parkingLotService.getLot("LOT-999")).willReturn(differentLot);

        ParkingLot response = parkingLotController.getLot("LOT-999");

        assertEquals("LOT-999", response.getLotId());
        assertEquals("Mandaluyong City", response.getLocation());
        assertEquals(200, response.getCapacity());
    }
}
