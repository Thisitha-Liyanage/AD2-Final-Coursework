package lk.ijse.ad2.parkingspace_service.Controller;

import lk.ijse.ad2.parkingspace_service.Dto.ParkingSpaceRequestDTO;
import lk.ijse.ad2.parkingspace_service.Dto.ParkingSpaceResponseDTO;
import lk.ijse.ad2.parkingspace_service.Service.ParkingSpaceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/parkingspaces")
public class ParkingSpaceController {

    private final ParkingSpaceService parkingSpaceService;

    @Autowired
    public ParkingSpaceController(ParkingSpaceService parkingSpaceService) {
        this.parkingSpaceService = parkingSpaceService;
    }

    @PostMapping
    public ResponseEntity<ParkingSpaceResponseDTO> createParkingSpace(@Valid @RequestBody ParkingSpaceRequestDTO requestDTO) {
        ParkingSpaceResponseDTO createdSpace = parkingSpaceService.createParkingSpace(requestDTO);
        return new ResponseEntity<>(createdSpace, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ParkingSpaceResponseDTO>> getAllParkingSpaces(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String zone,
            @RequestParam(required = false) Boolean available) {

        if (city != null || zone != null || available != null) {
            return ResponseEntity.ok(parkingSpaceService.filterParkingSpaces(city, zone, available));
        }
        return ResponseEntity.ok(parkingSpaceService.getAllParkingSpaces());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParkingSpaceResponseDTO> getParkingSpaceById(@PathVariable Long id) {
        return ResponseEntity.ok(parkingSpaceService.getParkingSpaceById(id));
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<ParkingSpaceResponseDTO>> getSpacesByOwner(@PathVariable Long ownerId) {
        return ResponseEntity.ok(parkingSpaceService.getSpacesByOwner(ownerId));
    }

    @PutMapping("/{id}/reserve")
    public ResponseEntity<ParkingSpaceResponseDTO> reserveSpace(@PathVariable Long id) {
        return ResponseEntity.ok(parkingSpaceService.reserveSpace(id));
    }

    @PutMapping("/{id}/release")
    public ResponseEntity<ParkingSpaceResponseDTO> releaseSpace(@PathVariable Long id) {
        return ResponseEntity.ok(parkingSpaceService.releaseSpace(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ParkingSpaceResponseDTO> updateStatus(
            @PathVariable Long id,
            @RequestParam Boolean isAvailable) {
        return ResponseEntity.ok(parkingSpaceService.updateStatus(id, isAvailable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParkingSpaceResponseDTO> updateParkingSpace(
            @PathVariable Long id,
            @Valid @RequestBody ParkingSpaceRequestDTO requestDTO) {
        return ResponseEntity.ok(parkingSpaceService.updateParkingSpace(id, requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParkingSpace(@PathVariable Long id) {
        parkingSpaceService.deleteParkingSpace(id);
        return ResponseEntity.noContent().build();
    }
}