package com.myproject.spring.smartpark;

import com.myproject.spring.smartpark.entity.ParkingLot;
import com.myproject.spring.smartpark.entity.Vehicle;
import com.myproject.spring.smartpark.repository.ParkingLotRepository;
import com.myproject.spring.smartpark.repository.VehicleRepository;
import com.myproject.spring.smartpark.service.ParkingSessionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class ParkingSessionConcurrencyTest {

    @Autowired
    private ParkingSessionService parkingSessionService;

    @Autowired
    private ParkingLotRepository parkingLotRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Test
    void concurrentCheckIns_shouldTriggerOptimisticLocking() throws Exception {
        // Arrange
        ParkingLot lot = new ParkingLot();
        lot.setLotId("LOT-123");
        lot.setCapacity(1);
        lot.setLocation("Test Location");
        lot.setOccupiedSpaces(0);
        lot.setCostPerMinute(2.0);
        parkingLotRepository.saveAndFlush(lot);

        Vehicle v1 = new Vehicle();
        v1.setLicensePlate("CAR-1");
        v1.setOwnerName("Owner One");
        vehicleRepository.save(v1);

        Vehicle v2 = new Vehicle();
        v2.setLicensePlate("CAR-2");
        v2.setOwnerName("Owner Two");
        vehicleRepository.save(v2);

        // Two concurrent check-ins
        ExecutorService executor = Executors.newFixedThreadPool(2);

        Callable<String> task1 = () -> {
            parkingSessionService.checkIn("CAR-1", "LOT-123");
            return "CAR-1 OK";
        };

        Callable<String> task2 = () -> {
            parkingSessionService.checkIn("CAR-2", "LOT-123");
            return "CAR-2 OK";
        };

        // Act
        List<Future<String>> results = executor.invokeAll(List.of(task1, task2));

        executor.shutdown();

        // Assert: one succeeds, one fails
        long successCount = results.stream()
                .filter(f -> {
                    try { f.get(); return true; }
                    catch (Exception e) { return false; }
                })
                .count();

        long failureCount = results.size() - successCount;

        assertEquals(1, successCount);
        assertEquals(1, failureCount);
    }
}
