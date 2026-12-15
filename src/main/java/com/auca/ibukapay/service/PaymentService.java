package com.auca.ibukapay.service;

import com.auca.ibukapay.model.Bill;
import com.auca.ibukapay.model.BillStatus;
import com.auca.ibukapay.model.Payment;
import com.auca.ibukapay.repository.BillRepository;
import com.auca.ibukapay.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BillRepository billRepository;

    // E1
    public String savePayment(Payment payment, UUID billId) {
        Optional<Bill> billOptional = billRepository.findById(billId);
        if (billOptional.isEmpty()) {
            return "The bill with that id does not exist";
        }
        Bill bill = billOptional.get();
        if (bill.getStatus() != BillStatus.PAID) {
            return "Payments are only for PAID bills";
        }
        payment.setPaidDate(LocalDate.now());
        payment.setBill(bill);
        paymentRepository.save(payment);
        return "Payment saved successfully";
    }

    // E2
    public List<Payment> getPaymentsBySubscriberPhone(String phone) {
        return paymentRepository.findPaymentsBySubscriberPhone(phone);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Optional<Payment> getPaymentById(UUID id) {
        return paymentRepository.findById(id);
    }

    // E3
    public String deletePayment(UUID id) {
        if (!paymentRepository.existsById(id)) {
            return "The payment with that id does not exist";
        }
        paymentRepository.deleteById(id);
        return "Payment deleted successfully";
    }
}
