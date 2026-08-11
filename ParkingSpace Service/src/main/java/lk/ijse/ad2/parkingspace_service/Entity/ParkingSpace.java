package lk.ijse.ad2.parkingspace_service.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "parking_spaces")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParkingSpace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String spaceCode;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String zone;

    @Column(nullable = false)
    private Long ownerId;

    @Column(nullable = false)
    private Boolean isAvailable = true;

    @Column(nullable = false)
    private Boolean isReserved = false;

    @Column(nullable = false)
    private BigDecimal hourlyRate;
}