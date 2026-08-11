package lk.ijse.ad2.parkingspace_service.Repo;

import lk.ijse.ad2.parkingspace_service.Entity.ParkingSpace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParkingSpaceRepo extends JpaRepository<ParkingSpace, Long> {

    @Query("SELECT DISTINCT p.city FROM ParkingSpace p")
    List<String> findDistinctCities();

    List<ParkingSpace> findByCityAndZone(String city, String zone);

    List<ParkingSpace> findByCityAndIsAvailableTrue(String city);

    List<ParkingSpace> findByOwnerId(Long ownerId);

    List<ParkingSpace> findByIsAvailable(Boolean isAvailable);
}