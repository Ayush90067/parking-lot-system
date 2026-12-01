
package com.parking.system.service;

import com.parking.system.model.Vehicle;
import com.parking.system.repository.VehicleRepository;
import com.parking.system.exception.VehicleAlreadyExistsException;
import com.parking.system.exception.VehicleNotFoundException;
import com.parking.system.dto.VehicleResponseDTO;
import com.parking.system.dto.VehicleRequestDTO;

import org.springframework.stereotype.Service;
import org.springframework.dao.DataIntegrityViolationException;
import com.parking.system.dto.VehicleUpdateRequestDTO;
import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Register a new vehicle
    public Vehicle registerVehicle(VehicleRequestDTO request) {

        // 1. Check for duplicate vehicle registration
        if ( vehicleRepository.existsByVehicleNumber(
                request.getVehicleNumber())) {

            throw new VehicleAlreadyExistsException(
                    "Vehicle already registered!"
            );
        }

        // 2. Convert Request DTO into Vehicle Entity
        Vehicle vehicle = new Vehicle();

        vehicle.setVehicleNumber(request.getVehicleNumber());
        vehicle.setBrand(request.getBrand());
        vehicle.setColor(request.getColor());
        vehicle.setVehicleType(request.getVehicleType());

        // 3. Save entity and handle database constraint violations
        try {
            return vehicleRepository.saveAndFlush(vehicle);

        } catch (DataIntegrityViolationException ex) {

            throw new VehicleAlreadyExistsException(
                    "Vehicle already registered!"
            );
        }
    }

    // Get vehicle by ID
    public Vehicle getVehicleById(Long id) {

        return vehicleRepository.findById(id)
                .orElseThrow(() ->
                        new VehicleNotFoundException(
                                "Vehicle not found with ID: " + id
                        )
                );
    }

    // Get all vehicles
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Get vehicle response using DTO
    public VehicleResponseDTO getVehicleResponseById(Long id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() ->
                        new VehicleNotFoundException(
                                "Vehicle not found with ID: " + id
                        )
                );

        return new VehicleResponseDTO(
                vehicle.getVehicleNumber(),
                vehicle.getBrand()
        );
    }


    public Vehicle updateVehicle(
            Long id,
            VehicleUpdateRequestDTO request) {

        // 1. Find the existing vehicle
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() ->
                        new VehicleNotFoundException(
                                "Vehicle not found with ID: " + id
                        )
                );

        // 2. Update vehicle details
        vehicle.setVehicleNumber(request.getVehicleNumber());
        vehicle.setBrand(request.getBrand());
        vehicle.setColor(request.getColor());
        vehicle.setVehicleType(request.getVehicleType());

        // 3. Save updated vehicle
        return vehicleRepository.saveAndFlush(vehicle);
    }

}

