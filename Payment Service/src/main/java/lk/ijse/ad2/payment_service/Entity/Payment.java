package lk.ijse.ad2.payment_service.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long parkingSpaceId;
    private BigDecimal amount;
    private String paymentStatus;
    private String transactionId;
    private LocalDateTime timestamp;

    public Payment(Long userId, Long parkingSpaceId, BigDecimal amount, String txnId, String status, LocalDateTime now) {
        this.userId = userId;
        this.parkingSpaceId = parkingSpaceId;
        this.amount = amount;
        this.paymentStatus = status;
        this.transactionId = txnId;
        this.timestamp = now;
    }
}