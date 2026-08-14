package lk.ijse.ad2.payment_service.Service;


import lk.ijse.ad2.payment_service.Dto.RequestDto;
import lk.ijse.ad2.payment_service.Dto.ResponseDto;
import org.springframework.stereotype.Service;


public interface PaymentService {

    /**
     * Processes mock payment data, simulates transaction flow, and persists the record.
     *
     * @param request Contains payment details including user ID, parking space ID, amount, and card details.
     * @return ReceiptResponse Object containing digital receipt information.
     */
    ResponseDto processPayment(RequestDto request);

    /**
     * Retrieves digital receipt details by transaction ID.
     *
     * @param transactionId Unique transaction identifier generated during payment.
     * @return ReceiptResponse Object containing transaction details.
     */
    ResponseDto getReceipt(String transactionId);
}