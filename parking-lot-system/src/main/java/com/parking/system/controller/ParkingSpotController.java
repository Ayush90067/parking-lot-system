package com.parking.system.controller;

import com.parking.system.model.ParkingSpot;
import com.parking.system.enums.VehicleType;
import com.parking.system.service.ParkingSpotService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking-spots")
public class ParkingSpotController {

    private final ParkingSpotService parkingSpotService;

    public ParkingSpotController(
            ParkingSpotService parkingSpotService) {
        this.parkingSpotService = parkingSpotService;
    }

    // Get all available parking spots
    @GetMapping("/available")
    public List<ParkingSpot> getAvailableSpots() {
        return parkingSpotService.getAvailableSpots();
    }

    // Get available parking spots by vehicle type
    @GetMapping("/available/{vehicleType}")
    public List<ParkingSpot> getAvailableSpotsByType(
            @PathVariable VehicleType vehicleType) {

        return parkingSpotService
                .getAvailableSpotsByType(vehicleType);
    }
}
