package com.myproject.spring.smartpark;

import com.myproject.spring.smartpark.entity.ParkingLot;
import com.myproject.spring.smartpark.repository.ParkingLotRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.orm.ObjectOptimisticLockingFailureException;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class OptimisticLockingTest {

    @Autowired
    private ParkingLotRepository parkingLotRepository;

    @Test
    void concurrentUpdates_shouldThrowOptimisticLockException() throws Exception {
        // Arrange
        ParkingLot lot = new ParkingLot();
        lot.setLotId("LOT-1");
        lot.setLocation("Test Location");
        lot.setCapacity(10);
        lot.setOccupiedSpaces(5);
        lot.setCostPerMinute(2.0);
        parkingLotRepository.saveAndFlush(lot);

        // Load the same entity twice (simulating two transactions)
        ParkingLot lotTx1 = parkingLotRepository.findById("LOT-1").get();
        ParkingLot lotTx2 = parkingLotRepository.findById("LOT-1").get();

        // Act
        lotTx1.setOccupiedSpaces(6);
        parkingLotRepository.saveAndFlush(lotTx1); // First commit succeeds

        lotTx2.setOccupiedSpaces(7);

        // Assert
        assertThrows(ObjectOptimisticLockingFailureException.class, () ->
                parkingLotRepository.saveAndFlush(lotTx2)
        );
    }
}

