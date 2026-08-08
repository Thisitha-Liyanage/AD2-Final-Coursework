package lk.ijse.ad2.vehicle_service.Service.Impl;

import lk.ijse.ad2.vehicle_service.Dto.VehicleDto;
import lk.ijse.ad2.vehicle_service.Entity.Vehicle;
import lk.ijse.ad2.vehicle_service.Repo.VehicleRepo;
import lk.ijse.ad2.vehicle_service.Service.VehicleService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepo vehicleRepository;

    @Override
    public VehicleDto registerVehicle(VehicleDto vehicleDTO) {
        Vehicle vehicle = new Vehicle();
        BeanUtils.copyProperties(vehicleDTO, vehicle);
        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        VehicleDto responseDTO = new VehicleDto();
        BeanUtils.copyProperties(savedVehicle, responseDTO);
        return responseDTO;
    }

    @Override
    public VehicleDto updateVehicle(Long id, VehicleDto vehicleDTO) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));

        vehicle.setLicensePlate(vehicleDTO.getLicensePlate());
        vehicle.setVehicleType(vehicleDTO.getVehicleType());
        vehicle.setModel(vehicleDTO.getModel());

        Vehicle updatedVehicle = vehicleRepository.save(vehicle);
        VehicleDto responseDTO = new VehicleDto();
        BeanUtils.copyProperties(updatedVehicle, responseDTO);
        return responseDTO;
    }

    @Override
    public VehicleDto getVehicleById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));
        VehicleDto dto = new VehicleDto();
        BeanUtils.copyProperties(vehicle, dto);
        return dto;
    }

    @Override
    public List<VehicleDto> getVehiclesByUserId(Long userId) {
        return vehicleRepository.findByUserId(userId).stream().map(vehicle -> {
            VehicleDto dto = new VehicleDto();
            BeanUtils.copyProperties(vehicle, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public List<VehicleDto> getAllVehicles() {
        return vehicleRepository.findAll().stream().map(vehicle -> {
            VehicleDto dto = new VehicleDto();
            BeanUtils.copyProperties(vehicle, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public VehicleDto trackEntry(String licensePlate) {
        Vehicle vehicle = vehicleRepository.findByLicensePlate(licensePlate)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with license plate: " + licensePlate));
        vehicle.setInsideParking(true);
        Vehicle updated = vehicleRepository.save(vehicle);

        VehicleDto dto = new VehicleDto();
        BeanUtils.copyProperties(updated, dto);
        return dto;
    }

    @Override
    public VehicleDto trackExit(String licensePlate) {
        Vehicle vehicle = vehicleRepository.findByLicensePlate(licensePlate)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with license plate: " + licensePlate));
        vehicle.setInsideParking(false);
        Vehicle updated = vehicleRepository.save(vehicle);

        VehicleDto dto = new VehicleDto();
        BeanUtils.copyProperties(updated, dto);
        return dto;
    }
}