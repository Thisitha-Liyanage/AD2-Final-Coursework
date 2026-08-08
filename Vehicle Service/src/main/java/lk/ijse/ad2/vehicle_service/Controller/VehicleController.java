package lk.ijse.ad2.vehicle_service.Controller;


import lk.ijse.ad2.vehicle_service.Dto.VehicleDto;
import lk.ijse.ad2.vehicle_service.Service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    // Register vehicle
    @PostMapping
    public ResponseEntity<VehicleDto> registerVehicle(@RequestBody VehicleDto vehicleDTO) {
        return new ResponseEntity<>(vehicleService.registerVehicle(vehicleDTO), HttpStatus.CREATED);
    }

    // Update vehicle
    @PutMapping("/{id}")
    public ResponseEntity<VehicleDto> updateVehicle(@PathVariable Long id, @RequestBody VehicleDto vehicleDTO) {
        return ResponseEntity.ok(vehicleService.updateVehicle(id, vehicleDTO));
    }

    // Get vehicle details by ID
    @GetMapping("/{id}")
    public ResponseEntity<VehicleDto> getVehicleById(@PathVariable Long id) {
        return ResponseEntity.ok(vehicleService.getVehicleById(id));
    }

    // Get vehicles linked to a user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<VehicleDto>> getVehiclesByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(vehicleService.getVehiclesByUserId(userId));
    }

    // Get all vehicles
    @GetMapping
    public ResponseEntity<List<VehicleDto>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    // Simulate entry
    @PatchMapping("/entry/{licensePlate}")
    public ResponseEntity<VehicleDto> simulateEntry(@PathVariable String licensePlate) {
        return ResponseEntity.ok(vehicleService.trackEntry(licensePlate));
    }

    // Simulate exit
    @PatchMapping("/exit/{licensePlate}")
    public ResponseEntity<VehicleDto> simulateExit(@PathVariable String licensePlate) {
        return ResponseEntity.ok(vehicleService.trackExit(licensePlate));
    }
}