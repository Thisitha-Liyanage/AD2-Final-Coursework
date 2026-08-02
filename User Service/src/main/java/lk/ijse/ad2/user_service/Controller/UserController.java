package lk.ijse.ad2.user_service.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/user")
public class UserController {

    @GetMapping("/")
    public String home() {
        return "User Service is running successfully!";
    }

    @GetMapping("/test")
    public String test() {
        return "User Service test endpoint is working!";
    }


}
