package com.auca.ibukapay.service;

import com.auca.ibukapay.model.PayCode;
import com.auca.ibukapay.repository.PayCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PayCodeService {

    @Autowired
    private PayCodeRepository payCodeRepository;

    public String savePayCode(PayCode payCode) {
        payCodeRepository.save(payCode);
        return "Pay code saved successfully";
    }

    public List<PayCode> getAllPayCodes() {
        return payCodeRepository.findAll();
    }

    public Optional<PayCode> getPayCodeById(UUID id) {
        return payCodeRepository.findById(id);
    }

    public String updatePayCode(UUID id, PayCode updated) {
        Optional<PayCode> existing = payCodeRepository.findById(id);
        if (existing.isEmpty()) {
            return "The pay code with that id does not exist";
        }
        PayCode payCode = existing.get();
        payCode.setCodeNumber(updated.getCodeNumber());
        payCode.setName(updated.getName());
        payCodeRepository.save(payCode);
        return "Pay code updated successfully";
    }

    public String deletePayCode(UUID id) {
        if (!payCodeRepository.existsById(id)) {
            return "The pay code with that id does not exist";
        }
        payCodeRepository.deleteById(id);
        return "Pay code deleted successfully";
    }

    // C2
    public List<PayCode> getFreePayCodes() {
        return payCodeRepository.findFreePayCodes();
    }
}
