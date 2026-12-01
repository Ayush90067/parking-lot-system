package com.parking.system.dto;

public class VehicleResponseDTO {

    private String vehicleNumber;
    private String brand;

    public VehicleResponseDTO(String vehicleNumber, String brand) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getBrand() {
        return brand;
    }
}
