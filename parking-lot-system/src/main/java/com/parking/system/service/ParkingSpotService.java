package com.parking.system.service;

import com.parking.system.model.ParkingSpot;
import com.parking.system.enums.VehicleType;
import com.parking.system.repository.ParkingSpotRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParkingSpotService {

    private final ParkingSpotRepository parkingSpotRepository;

    public ParkingSpotService(
            ParkingSpotRepository parkingSpotRepository) {
        this.parkingSpotRepository = parkingSpotRepository;
    }

    // Get all available parking spots
    public List<ParkingSpot> getAvailableSpots() {
        return parkingSpotRepository.findByOccupiedFalse();
    }

    // Get available spots according to vehicle type
    public List<ParkingSpot> getAvailableSpotsByType(
            VehicleType vehicleType) {

        return parkingSpotRepository
                .findBySpotTypeAndOccupiedFalse(vehicleType);
    }
}
