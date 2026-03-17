package com.myproject.spring.smartpark.service;

import com.myproject.spring.smartpark.dto.request.ParkingLotRequestDto;
import com.myproject.spring.smartpark.dto.response.ParkingLotResponseDto;
import com.myproject.spring.smartpark.entity.ParkingLot;
import com.myproject.spring.smartpark.exception.*;
import com.myproject.spring.smartpark.repository.ParkingLotRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParkingLotService {
    private final ParkingLotRepository parkingLotRepository;

    public List<ParkingLot> getAllLots() {
        return parkingLotRepository.findAll();
    }

    public ParkingLot getLot(String lotId) {
        return parkingLotRepository.findById(lotId).orElseThrow(()-> new ResourceNotFoundException("Parking lot not found."));
    }

    public ParkingLot createLot(ParkingLot lot) {
        if(parkingLotRepository.findById(lot.getLotId()).isPresent()) {
            throw new ResourceAlreadyExistsException("Parking lot with the same ID already exists.");
        } else if(lot.getCapacity() <= 0) {
            throw new ParkingLotCapacityBelowZeroException("Capacity cannot be less than or equals to zero.");
        }
        return parkingLotRepository.save(lot);
    }

    @Transactional
    public ParkingLot updateLot(String lotId, ParkingLot updated) {
        ParkingLot existing = getLot(lotId);

        existing.setLocation(updated.getLocation());
        existing.setCapacity(updated.getCapacity());
        existing.setCostPerMinute(updated.getCostPerMinute());

        if (existing.getOccupiedSpaces() > existing.getCapacity()) {
            throw new ParkingLotCapacityLessThanOccupiedSpacesException("Capacity cannot be less than occupied spaces");
        } else if(existing.getCapacity() <= 0) {
            throw new ParkingLotCapacityBelowZeroException("Capacity cannot be less than or equals to zero.");
        }

        return parkingLotRepository.save(existing);
    }

    public void incrementOccupiedSpaces(ParkingLot lot) {
        if(lot.getOccupiedSpaces() >= lot.getCapacity()) {
            throw new ParkingLotFullException("Parking lot is full.");
        }
        lot.setOccupiedSpaces(lot.getOccupiedSpaces() + 1);
        parkingLotRepository.saveAndFlush(lot);
    }

    public void decrementOccupiedSpaces(ParkingLot lot) {
        if(lot.getOccupiedSpaces() <= 0) {
            throw new ParkingLotOccupiedSpacesBelowZeroException("Occupied spaces cannot go below zero.");
        }
        lot.setOccupiedSpaces(lot.getOccupiedSpaces() - 1);
        parkingLotRepository.saveAndFlush(lot);
    }
}
