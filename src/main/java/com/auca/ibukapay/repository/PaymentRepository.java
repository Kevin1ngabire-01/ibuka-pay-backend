package com.auca.ibukapay.repository;

import com.auca.ibukapay.model.Bill;
import com.auca.ibukapay.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, UUID> {

    // E2: JPQL (path navigation, ORDER BY) - payment history of a subscriber
    @Query("SELECT d FROM Payment d WHERE d.bill.subscriber.phone = :phone ORDER BY d.paidDate DESC")
    List<Payment> findPaymentsBySubscriberPhone(@Param("phone") String phone);

    // E3: DERIVED (existsBy)
    boolean existsByBill(Bill bill);
}
