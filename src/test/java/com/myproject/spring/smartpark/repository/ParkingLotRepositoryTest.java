package com.myproject.spring.smartpark.repository;

import com.myproject.spring.smartpark.entity.ParkingLot;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
class ParkingLotRepositoryTest {

    @Autowired
    private ParkingLotRepository parkingLotRepository;

    @Test
    void saveAndFindById_shouldWork() {
        ParkingLot lot = new ParkingLot();
        lot.setLotId("LOT-1");
        lot.setLocation("Test Location");
        lot.setCapacity(10);
        lot.setOccupiedSpaces(0);
        lot.setCostPerMinute(2.0);
        parkingLotRepository.save(lot);

        Optional<ParkingLot> result = parkingLotRepository.findById("LOT-1");

        assertTrue(result.isPresent());
        assertEquals("LOT-1", result.get().getLotId());
    }
}
