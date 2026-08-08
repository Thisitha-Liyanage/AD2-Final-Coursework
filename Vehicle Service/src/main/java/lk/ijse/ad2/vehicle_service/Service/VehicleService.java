package lk.ijse.ad2.vehicle_service.Service;

import lk.ijse.ad2.vehicle_service.Dto.VehicleDto;
import java.util.List;

public interface VehicleService {
    VehicleDto registerVehicle(VehicleDto vehicleDTO);
    VehicleDto updateVehicle(Long id, VehicleDto vehicleDTO);
    VehicleDto getVehicleById(Long id);
    List<VehicleDto> getVehiclesByUserId(Long userId);
    List<VehicleDto> getAllVehicles();
    VehicleDto trackEntry(String licensePlate);
    VehicleDto trackExit(String licensePlate);
}