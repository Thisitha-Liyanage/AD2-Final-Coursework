package lk.ijse.ad2.payment_service.Controller;


import lk.ijse.ad2.payment_service.Dto.RequestDto;
import lk.ijse.ad2.payment_service.Dto.ResponseDto;
import lk.ijse.ad2.payment_service.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/process")
    public ResponseEntity<ResponseDto> processPayment(@RequestBody RequestDto request) {
        System.out.println(request + "==================================== req");
        ResponseDto response = paymentService.processPayment(request);
        System.out.println(response + " ============================== res ");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/receipt/{transactionId}")
    public ResponseEntity<ResponseDto> getReceipt(@PathVariable String transactionId) {
        ResponseDto response = paymentService.getReceipt(transactionId);
        return ResponseEntity.ok(response);
    }
}