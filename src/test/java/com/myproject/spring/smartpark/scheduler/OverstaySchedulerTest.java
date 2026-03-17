package com.myproject.spring.smartpark.scheduler;

import com.myproject.spring.smartpark.config.OverstayPropertiesConfig;
import com.myproject.spring.smartpark.entity.ParkingLot;
import com.myproject.spring.smartpark.entity.ParkingSession;
import com.myproject.spring.smartpark.repository.ParkingSessionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class OverstaySchedulerTest {

    @Mock
    private ParkingSessionRepository parkingSessionRepository;

    @Mock
    private OverstayPropertiesConfig overstayPropertiesConfig;

    @InjectMocks
    private OverstayScheduler scheduler;

    @Test
    void scheduler_shouldSkip_whenDisabled() {
        given(overstayPropertiesConfig.isEnabled()).willReturn(false);

        scheduler.autoCheckoutOverstayedVehicles();

        verify(parkingSessionRepository, never()).findByIsVehicleParkedTrueAndIsVehicleOverstayedFalse();
    }

    @Test
    void scheduler_shouldAutoCheckoutOverstayedVehicles() {
        ParkingLot lot = new ParkingLot();
        lot.setLocation("Test Location");
        lot.setCostPerMinute(2.0);
        lot.setOccupiedSpaces(1);

        ParkingSession session = new ParkingSession();
        session.setParkingLot(lot);
        session.setCheckInTime(LocalDateTime.now().minusMinutes(20));
        session.setIsVehicleParked(true);

        given(overstayPropertiesConfig.isEnabled()).willReturn(true);
        given(overstayPropertiesConfig.getMinutes()).willReturn(15);
        given(parkingSessionRepository.findByIsVehicleParkedTrueAndIsVehicleOverstayedFalse())
                .willReturn(List.of(session));

        scheduler.autoCheckoutOverstayedVehicles();

        assertFalse(session.getIsVehicleParked());
        assertNotNull(session.getCheckOutTime());
        assertEquals(40.0, session.getTotalCost());
    }
}
