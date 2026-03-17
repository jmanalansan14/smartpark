package com.myproject.spring.smartpark.service;

import com.myproject.spring.smartpark.entity.ParkingLot;
import com.myproject.spring.smartpark.exception.ResourceNotFoundException;
import com.myproject.spring.smartpark.repository.ParkingLotRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class ParkingLotServiceTest {

    @Mock
    private ParkingLotRepository parkingLotRepository;

    @InjectMocks
    private ParkingLotService parkingLotService;

    private ParkingLot lot;

    @BeforeEach
    void setup() {
        lot = new ParkingLot();
        lot.setLotId("LOT-1");
        lot.setCapacity(10);
        lot.setOccupiedSpaces(5);
    }

    @Test
    void updateLot_shouldUpdateFields() {
        ParkingLot updated = new ParkingLot();
        updated.setLotId("LOT-1");
        updated.setLocation("New Location");
        updated.setCapacity(20);

        given(parkingLotRepository.findById("LOT-1"))
                .willReturn(Optional.of(lot));
        given(parkingLotRepository.save(lot))
                .willReturn(lot);

        ParkingLot result = parkingLotService.updateLot("LOT-1", updated);

        assertEquals(20, result.getCapacity());
    }

    @Test
    void getLot_shouldReturnLot_whenExists() {
        given(parkingLotRepository.findById("LOT-1"))
                .willReturn(Optional.of(lot));

        ParkingLot result = parkingLotService.getLot("LOT-1");

        assertEquals("LOT-1", result.getLotId());
    }

    @Test
    void getLot_shouldThrowException_whenNotFound() {
        given(parkingLotRepository.findById("LOT-1"))
                .willReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () ->
                parkingLotService.getLot("LOT-1")
        );
    }

    @Test
    void incrementOccupiedSpaces_shouldIncreaseCount() {
        parkingLotService.incrementOccupiedSpaces(lot);
        assertEquals(6, lot.getOccupiedSpaces());
    }

    @Test
    void decrementOccupiedSpaces_shouldDecreaseCount() {
        parkingLotService.decrementOccupiedSpaces(lot);
        assertEquals(4, lot.getOccupiedSpaces());
    }

    @Test
    void createLot_shouldSaveAndReturnParkingLot() {
        ParkingLot newLot = new ParkingLot();
        newLot.setLotId("LOT-2");
        newLot.setLocation("BGC");
        newLot.setCapacity(50);
        newLot.setOccupiedSpaces(0);
        newLot.setCostPerMinute(3.0);

        given(parkingLotRepository.save(newLot)).willReturn(newLot);

        ParkingLot result = parkingLotService.createLot(newLot);

        assertEquals("LOT-2", result.getLotId());
        assertEquals("BGC", result.getLocation());
        assertEquals(50, result.getCapacity());
        assertEquals(0, result.getOccupiedSpaces());
        assertEquals(3.0, result.getCostPerMinute());
    }

    @Test
    void createLot_shouldSaveMultipleLots() {
        ParkingLot lot1 = new ParkingLot();
        lot1.setLotId("LOT-A");
        lot1.setLocation("Location A");
        lot1.setCapacity(100);
        lot1.setOccupiedSpaces(0);
        lot1.setCostPerMinute(2.5);

        ParkingLot lot2 = new ParkingLot();
        lot2.setLotId("LOT-B");
        lot2.setLocation("Location B");
        lot2.setCapacity(75);
        lot2.setOccupiedSpaces(0);
        lot2.setCostPerMinute(3.5);

        given(parkingLotRepository.save(lot1)).willReturn(lot1);
        given(parkingLotRepository.save(lot2)).willReturn(lot2);

        ParkingLot result1 = parkingLotService.createLot(lot1);
        ParkingLot result2 = parkingLotService.createLot(lot2);

        assertEquals("LOT-A", result1.getLotId());
        assertEquals("LOT-B", result2.getLotId());
    }

    @Test
    void createLot_shouldHandleLotWithDifferentCostPerMinute() {
        ParkingLot lot1 = new ParkingLot();
        lot1.setLotId("LOT-CHEAP");
        lot1.setCapacity(10);
        lot1.setCostPerMinute(1.0);

        ParkingLot lot2 = new ParkingLot();
        lot2.setLotId("LOT-EXPENSIVE");
        lot2.setCapacity(100);
        lot2.setCostPerMinute(5.5);

        given(parkingLotRepository.save(lot1)).willReturn(lot1);
        given(parkingLotRepository.save(lot2)).willReturn(lot2);

        ParkingLot result1 = parkingLotService.createLot(lot1);
        ParkingLot result2 = parkingLotService.createLot(lot2);

        assertEquals(1.0, result1.getCostPerMinute());
        assertEquals(5.5, result2.getCostPerMinute());
    }

    @Test
    void getAllLots_shouldReturnAllParkingLots() {
        ParkingLot lot1 = new ParkingLot();
        lot1.setLotId("LOT-1");
        lot1.setCapacity(100);

        ParkingLot lot2 = new ParkingLot();
        lot2.setLotId("LOT-2");
        lot2.setCapacity(75);

        ParkingLot lot3 = new ParkingLot();
        lot3.setLotId("LOT-3");
        lot3.setCapacity(50);

        java.util.List<ParkingLot> lots = java.util.Arrays.asList(lot1, lot2, lot3);

        given(parkingLotRepository.findAll()).willReturn(lots);

        java.util.List<ParkingLot> result = parkingLotService.getAllLots();

        assertEquals(3, result.size());
        assertEquals("LOT-1", result.get(0).getLotId());
        assertEquals("LOT-2", result.get(1).getLotId());
        assertEquals("LOT-3", result.get(2).getLotId());
    }

    @Test
    void getAllLots_shouldReturnEmptyListWhenNoLots() {
        given(parkingLotRepository.findAll()).willReturn(java.util.Collections.emptyList());

        java.util.List<ParkingLot> result = parkingLotService.getAllLots();

        assertEquals(0, result.size());
        assertTrue(result.isEmpty());
    }

    @Test
    void getAllLots_shouldReturnSingleLot() {
        java.util.List<ParkingLot> lots = java.util.Collections.singletonList(lot);

        given(parkingLotRepository.findAll()).willReturn(lots);

        java.util.List<ParkingLot> result = parkingLotService.getAllLots();

        assertEquals(1, result.size());
        assertEquals("LOT-1", result.get(0).getLotId());
    }

    @Test
    void createLot_shouldHandleLotWithFullCapacity() {
        ParkingLot fullLot = new ParkingLot();
        fullLot.setLotId("LOT-FULL");
        fullLot.setLocation("Downtown");
        fullLot.setCapacity(50);
        fullLot.setOccupiedSpaces(50);
        fullLot.setCostPerMinute(4.0);

        given(parkingLotRepository.save(fullLot)).willReturn(fullLot);

        ParkingLot result = parkingLotService.createLot(fullLot);

        assertEquals(50, result.getOccupiedSpaces());
        assertEquals(50, result.getCapacity());
    }

    @Test
    void getAllLots_shouldReturnLotsWithDifferentOccupancyLevels() {
        ParkingLot emptyLot = new ParkingLot();
        emptyLot.setLotId("LOT-EMPTY");
        emptyLot.setCapacity(100);
        emptyLot.setOccupiedSpaces(0);

        ParkingLot partialLot = new ParkingLot();
        partialLot.setLotId("LOT-PARTIAL");
        partialLot.setCapacity(100);
        partialLot.setOccupiedSpaces(50);

        ParkingLot fullLot = new ParkingLot();
        fullLot.setLotId("LOT-FULL");
        fullLot.setCapacity(100);
        fullLot.setOccupiedSpaces(100);

        java.util.List<ParkingLot> lots = java.util.Arrays.asList(emptyLot, partialLot, fullLot);

        given(parkingLotRepository.findAll()).willReturn(lots);

        java.util.List<ParkingLot> result = parkingLotService.getAllLots();

        assertEquals(3, result.size());
        assertEquals(0, result.get(0).getOccupiedSpaces());
        assertEquals(50, result.get(1).getOccupiedSpaces());
        assertEquals(100, result.get(2).getOccupiedSpaces());
    }

}
