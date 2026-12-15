package com.auca.ibukapay.controller;

import com.auca.ibukapay.model.PayCode;
import com.auca.ibukapay.service.PayCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/pay-codes")
public class PayCodeController {

    @Autowired
    private PayCodeService payCodeService;

    @PostMapping("/save")
    public ResponseEntity<String> savePayCode(@RequestBody PayCode payCode) {
        String message = payCodeService.savePayCode(payCode);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<PayCode>> getAllPayCodes() {
        return new ResponseEntity<>(payCodeService.getAllPayCodes(), HttpStatus.OK);
    }

    // C2
    @GetMapping("/free")
    public ResponseEntity<List<PayCode>> getFreePayCodes() {
        return new ResponseEntity<>(payCodeService.getFreePayCodes(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPayCodeById(@PathVariable UUID id) {
        Optional<PayCode> payCode = payCodeService.getPayCodeById(id);
        if (payCode.isPresent()) {
            return new ResponseEntity<>(payCode.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The pay code with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updatePayCode(@PathVariable UUID id, @RequestBody PayCode payCode) {
        String message = payCodeService.updatePayCode(id, payCode);
        if (message.equals("Pay code updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletePayCode(@PathVariable UUID id) {
        String message = payCodeService.deletePayCode(id);
        if (message.equals("Pay code deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }
}
