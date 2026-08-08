package lk.ijse.ad2.vehicle_service.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "vehicles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String licensePlate;

    @Column(nullable = false)
    private String vehicleType; // e.g., CAR, BIKE, TRUCK

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    private Long userId; // Links vehicle to a specific User

    private boolean isInsideParking = false; // Tracks entry/exit status
}