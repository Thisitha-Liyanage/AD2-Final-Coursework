package lk.ijse.ad2.payment_service.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/payment")
public class PaymentController {
    @GetMapping("/")
    public String payment() {
        return "Payment Service is running successfully!";
    }
}
