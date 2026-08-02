package lk.ijse.ad2.parkingspace_service.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/parking")
public class Parking_Controller {
    @GetMapping("/")
    public String home() {
        return "parking Service is running successfully!";
    }

    @GetMapping("/test")
    public String test() {
        return "parking Service test endpoint is working!";
    }
}
