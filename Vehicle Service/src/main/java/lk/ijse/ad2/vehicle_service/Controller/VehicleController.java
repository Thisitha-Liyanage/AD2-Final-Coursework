package lk.ijse.ad2.vehicle_service.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/vehicle")
public class VehicleController {
    @GetMapping("/")
    public String getVehicle() {
        return "Vehicle Service is running";
    }
}
