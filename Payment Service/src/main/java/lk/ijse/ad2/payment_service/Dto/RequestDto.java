package lk.ijse.ad2.payment_service.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RequestDto {
    private Long userId;
    private Long parkingSpaceId;
    private BigDecimal amount;
    private String cardNumber;
    private String expiryDate;
    private String cvv;

}