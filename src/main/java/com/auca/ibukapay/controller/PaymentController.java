package com.auca.ibukapay.controller;

import com.auca.ibukapay.model.Payment;
import com.auca.ibukapay.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // E1
    @PostMapping("/save")
    public ResponseEntity<String> savePayment(@RequestBody Payment payment, @RequestParam UUID billId) {
        String message = paymentService.savePayment(payment, billId);
        if (message.equals("Payment saved successfully")) {
            return new ResponseEntity<>(message, HttpStatus.CREATED);
        } else if (message.equals("Payments are only for PAID bills")) {
            return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Payment>> getAllPayments() {
        return new ResponseEntity<>(paymentService.getAllPayments(), HttpStatus.OK);
    }

    // E2
    @GetMapping("/subscriber/{phone}")
    public ResponseEntity<List<Payment>> getPaymentsBySubscriberPhone(@PathVariable String phone) {
        return new ResponseEntity<>(paymentService.getPaymentsBySubscriberPhone(phone), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPaymentById(@PathVariable UUID id) {
        Optional<Payment> payment = paymentService.getPaymentById(id);
        if (payment.isPresent()) {
            return new ResponseEntity<>(payment.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The payment with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    // E3
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletePayment(@PathVariable UUID id) {
        String message = paymentService.deletePayment(id);
        if (message.equals("Payment deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }
}
