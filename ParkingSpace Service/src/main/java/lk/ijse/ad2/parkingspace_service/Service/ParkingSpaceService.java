package lk.ijse.ad2.parkingspace_service.Service;



import lk.ijse.ad2.parkingspace_service.Dto.ParkingSpaceResponseDTO;
import lk.ijse.ad2.parkingspace_service.Dto.ParkingSpaceRequestDTO;

import java.util.List;

public interface ParkingSpaceService {

    ParkingSpaceResponseDTO createParkingSpace(ParkingSpaceRequestDTO requestDTO);

    ParkingSpaceResponseDTO updateParkingSpace(Long id, ParkingSpaceRequestDTO requestDTO);

    ParkingSpaceResponseDTO getParkingSpaceById(Long id);

    List<ParkingSpaceResponseDTO> getAllParkingSpaces();

    List<ParkingSpaceResponseDTO> filterParkingSpaces(String city, String zone, Boolean available);

    List<ParkingSpaceResponseDTO> getSpacesByOwner(Long ownerId);

    ParkingSpaceResponseDTO reserveSpace(Long id);

    ParkingSpaceResponseDTO releaseSpace(Long id);

    ParkingSpaceResponseDTO updateStatus(Long id, Boolean isAvailable);

    void deleteParkingSpace(Long id);
}