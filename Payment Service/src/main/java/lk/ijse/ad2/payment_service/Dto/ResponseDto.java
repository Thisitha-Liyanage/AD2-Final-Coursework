package lk.ijse.ad2.payment_service.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ResponseDto {
    private String transactionId;
    private Long userId;
    private Long parkingSpaceId;
    private BigDecimal amount;
    private String status;
    private LocalDateTime timestamp;
}
