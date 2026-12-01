package com.parking.system.repository;

import com.parking.system.model.ParkingSpot;
import com.parking.system.enums.VehicleType;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParkingSpotRepository  extends JpaRepository<ParkingSpot, Long>{

    List<ParkingSpot> findByOccupiedFalse();

    List<ParkingSpot> findBySpotTypeAndOccupiedFalse(
            VehicleType spotType
    );
}
