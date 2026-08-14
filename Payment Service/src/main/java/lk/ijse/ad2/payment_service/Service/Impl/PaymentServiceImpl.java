package lk.ijse.ad2.payment_service.Service.Impl;


import lk.ijse.ad2.payment_service.Dto.RequestDto;
import lk.ijse.ad2.payment_service.Dto.ResponseDto;
import lk.ijse.ad2.payment_service.Entity.Payment;
import lk.ijse.ad2.payment_service.Repo.PaymentRepo;
import lk.ijse.ad2.payment_service.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepo paymentRepository;

    @Override
    public ResponseDto processPayment(RequestDto request) {
        // Validate mock card data
        boolean isValidCard = validateMockCardDetails(request.getCardNumber(), request.getCvv());

        String status = isValidCard ? "SUCCESS" : "FAILED";
        String txnId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();


        Payment payment = new Payment(
                request.getUserId(),
                request.getParkingSpaceId(),
                request.getAmount(),
                txnId,
                status,
                LocalDateTime.now()
        );

        Payment savedPayment = paymentRepository.save(payment);

        return new ResponseDto(
                savedPayment.getTransactionId(),
                savedPayment.getUserId(),
                savedPayment.getParkingSpaceId(),
                savedPayment.getAmount(),
                savedPayment.getPaymentStatus(),
                savedPayment.getTimestamp()
        );
    }

    public ResponseDto getReceipt(String transactionId) {
        Payment payment = paymentRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found with ID: " + transactionId));

        return new ResponseDto(
                payment.getTransactionId(),
                payment.getUserId(),
                payment.getParkingSpaceId(),
                payment.getAmount(),
                payment.getPaymentStatus(),
                payment.getTimestamp()
        );
    }

    private boolean validateMockCardDetails(String cardNumber, String cvv) {
        return cardNumber != null && cardNumber.length() == 16 && cvv != null && cvv.length() == 3;
    }
}