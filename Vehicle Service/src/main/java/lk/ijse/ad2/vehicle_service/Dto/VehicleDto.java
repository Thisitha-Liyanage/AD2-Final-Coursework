package lk.ijse.ad2.vehicle_service.Dto;

import lombok.Data;

@Data
public class VehicleDto {
    private Long id;
    private String licensePlate;
    private String vehicleType;
    private String model;
    private Long userId;
    private boolean isInsideParking;
}