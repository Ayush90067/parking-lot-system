package com.parking.system.controller;

import com.parking.system.model.Vehicle;
import com.parking.system.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.parking.system.dto.VehicleResponseDTO;
import com.parking.system.dto.VehicleRequestDTO;
import com.parking.system.dto.VehicleUpdateRequestDTO;


@RestController
@RequestMapping("/api/vehicles")

public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping
    public ResponseEntity<VehicleResponseDTO> registerVehicle(
          @Valid @RequestBody VehicleRequestDTO request) {

        Vehicle savedVehicle = vehicleService.registerVehicle(request);

        VehicleResponseDTO response = new VehicleResponseDTO(
                savedVehicle.getVehicleNumber(),
                savedVehicle.getBrand()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(
            @PathVariable Long id) {

        Vehicle vehicle = vehicleService.getVehicleById(id);

        return ResponseEntity.ok(vehicle);
    }

    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles() {

        List<Vehicle> vehicles = vehicleService.getAllVehicles();

        return ResponseEntity.ok(vehicles);
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<VehicleResponseDTO> getVehicleDetails(
            @PathVariable Long id) {

        VehicleResponseDTO response =
                vehicleService.getVehicleResponseById(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleResponseDTO> updateVehicle(
            @PathVariable Long id,
            @Valid @RequestBody VehicleUpdateRequestDTO request) {

        Vehicle updatedVehicle = vehicleService.updateVehicle(id, request);

        VehicleResponseDTO response = new VehicleResponseDTO(
                updatedVehicle.getVehicleNumber(),
                updatedVehicle.getBrand()
        );

        return ResponseEntity.ok(response);
    }
}
