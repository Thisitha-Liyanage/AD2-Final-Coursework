package lk.ijse.ad2.payment_service.Repo;


import lk.ijse.ad2.payment_service.Entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepo extends JpaRepository<Payment, Long> {
    Optional<Payment> findByTransactionId(String transactionId);
}