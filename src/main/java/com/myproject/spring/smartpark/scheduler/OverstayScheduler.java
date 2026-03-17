package com.myproject.spring.smartpark.scheduler;

import com.myproject.spring.smartpark.config.OverstayPropertiesConfig;
import com.myproject.spring.smartpark.entity.ParkingSession;
import com.myproject.spring.smartpark.repository.ParkingSessionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class OverstayScheduler {

    private final ParkingSessionRepository parkingSessionRepository;
    private final OverstayPropertiesConfig overstayPropertiesConfig;

    @Scheduled(fixedRate = 60000)
    @Transactional
    public void autoCheckoutOverstayedVehicles() {
        if (!overstayPropertiesConfig.isEnabled()) {
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        int limit = overstayPropertiesConfig.getMinutes();

        List<ParkingSession> activeSessions = parkingSessionRepository.findByIsVehicleParkedTrueAndIsVehicleOverstayedFalse();

        for (ParkingSession session : activeSessions) {

            long minutesParked = Duration.between(session.getCheckInTime(), now).toMinutes();

            if (minutesParked > limit) {
                session.setCheckOutTime(now);
                session.setIsVehicleParked(false);
                session.setIsVehicleOverstayed(true);

                double cost = minutesParked * session.getParkingLot().getCostPerMinute();
                session.setTotalCost(cost);

                session.getParkingLot().setOccupiedSpaces(
                        session.getParkingLot().getOccupiedSpaces() - 1
                );

                parkingSessionRepository.save(session);
            }
        }
    }
}
