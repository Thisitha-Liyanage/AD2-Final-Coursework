package lk.ijse.ad2.parkingspace_service.Service.Impl;

import lk.ijse.ad2.parkingspace_service.Dto.ParkingSpaceRequestDTO;
import lk.ijse.ad2.parkingspace_service.Dto.ParkingSpaceResponseDTO;
import lk.ijse.ad2.parkingspace_service.Entity.ParkingSpace;
import lk.ijse.ad2.parkingspace_service.Repo.ParkingSpaceRepo;
import lk.ijse.ad2.parkingspace_service.Service.ParkingSpaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ParkingSpaceServiceImpl implements ParkingSpaceService {

    private final ParkingSpaceRepo parkingSpaceRepository;

    @Autowired
    public ParkingSpaceServiceImpl(ParkingSpaceRepo parkingSpaceRepository) {
        this.parkingSpaceRepository = parkingSpaceRepository;
    }

    @Override
    public ParkingSpaceResponseDTO createParkingSpace(ParkingSpaceRequestDTO requestDTO) {
        // Convert DTO to Entity manually
        ParkingSpace space = mapToEntity(requestDTO);
        space.setIsAvailable(true);
        space.setIsReserved(false);

        ParkingSpace savedSpace = parkingSpaceRepository.save(space);

        // Convert Entity to Response DTO manually
        return mapToDTO(savedSpace);
    }

    @Override
    public ParkingSpaceResponseDTO updateParkingSpace(Long id, ParkingSpaceRequestDTO requestDTO) {
        ParkingSpace existingSpace = findEntityById(id);

        // Map updated fields from DTO into the existing Entity
        existingSpace.setSpaceCode(requestDTO.getSpaceCode());
        existingSpace.setCity(requestDTO.getCity());
        existingSpace.setZone(requestDTO.getZone());
        existingSpace.setOwnerId(requestDTO.getOwnerId());
        existingSpace.setHourlyRate(requestDTO.getHourlyRate());

        ParkingSpace updatedSpace = parkingSpaceRepository.save(existingSpace);
        return mapToDTO(updatedSpace);
    }

    @Override
    public ParkingSpaceResponseDTO getParkingSpaceById(Long id) {
        ParkingSpace space = findEntityById(id);
        return mapToDTO(space);
    }

    @Override
    public List<ParkingSpaceResponseDTO> getAllParkingSpaces() {
        return parkingSpaceRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ParkingSpaceResponseDTO> filterParkingSpaces(String city, String zone, Boolean available) {
        List<ParkingSpace> result;

        if (city != null && zone != null) {
            result = parkingSpaceRepository.findByCityAndZone(city, zone);
        } else if (city != null && Boolean.TRUE.equals(available)) {
            result = parkingSpaceRepository.findByCityAndIsAvailableTrue(city);
        } else if (available != null) {
            result = parkingSpaceRepository.findByIsAvailable(available);
        } else {
            result = parkingSpaceRepository.findAll();
        }

        return result.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ParkingSpaceResponseDTO> getSpacesByOwner(Long ownerId) {
        return parkingSpaceRepository.findByOwnerId(ownerId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ParkingSpaceResponseDTO reserveSpace(Long id) {
        ParkingSpace space = findEntityById(id);
        if (!space.getIsAvailable() || space.getIsReserved()) {
            throw new IllegalStateException("Parking space is currently unavailable for reservation.");
        }
        space.setIsReserved(true);
        space.setIsAvailable(false);

        ParkingSpace savedSpace = parkingSpaceRepository.save(space);
        return mapToDTO(savedSpace);
    }

    @Override
    public ParkingSpaceResponseDTO releaseSpace(Long id) {
        ParkingSpace space = findEntityById(id);
        space.setIsReserved(false);
        space.setIsAvailable(true);

        ParkingSpace savedSpace = parkingSpaceRepository.save(space);
        return mapToDTO(savedSpace);
    }

    @Override
    public ParkingSpaceResponseDTO updateStatus(Long id, Boolean isAvailable) {
        ParkingSpace space = findEntityById(id);
        space.setIsAvailable(isAvailable);
        if (Boolean.TRUE.equals(isAvailable)) {
            space.setIsReserved(false);
        }

        ParkingSpace savedSpace = parkingSpaceRepository.save(space);
        return mapToDTO(savedSpace);
    }

    @Override
    public void deleteParkingSpace(Long id) {
        ParkingSpace space = findEntityById(id);
        parkingSpaceRepository.delete(space);
    }

    private ParkingSpace findEntityById(Long id) {
        return parkingSpaceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parking Space not found with ID: " + id));
    }

    // Helper method to convert RequestDTO to Entity
    private ParkingSpace mapToEntity(ParkingSpaceRequestDTO requestDTO) {
        ParkingSpace space = new ParkingSpace();
        space.setSpaceCode(requestDTO.getSpaceCode());
        space.setCity(requestDTO.getCity());
        space.setZone(requestDTO.getZone());
        space.setOwnerId(requestDTO.getOwnerId());
        space.setHourlyRate(requestDTO.getHourlyRate());
        return space;
    }

    // Helper method to convert Entity to ResponseDTO
    private ParkingSpaceResponseDTO mapToDTO(ParkingSpace space) {
        ParkingSpaceResponseDTO dto = new ParkingSpaceResponseDTO();
        dto.setId(space.getId());
        dto.setSpaceCode(space.getSpaceCode());
        dto.setCity(space.getCity());
        dto.setZone(space.getZone());
        dto.setOwnerId(space.getOwnerId());
        dto.setIsAvailable(space.getIsAvailable());
        dto.setIsReserved(space.getIsReserved());
        dto.setHourlyRate(space.getHourlyRate());
        return dto;
    }
}