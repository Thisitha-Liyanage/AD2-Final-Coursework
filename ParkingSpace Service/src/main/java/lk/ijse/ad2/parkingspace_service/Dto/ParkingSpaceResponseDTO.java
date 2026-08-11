package lk.ijse.ad2.parkingspace_service.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParkingSpaceResponseDTO {

    private Long id;
    private String spaceCode;
    private String city;
    private String zone;
    private Long ownerId;
    private Boolean isAvailable;
    private Boolean isReserved;
    private BigDecimal hourlyRate;
}