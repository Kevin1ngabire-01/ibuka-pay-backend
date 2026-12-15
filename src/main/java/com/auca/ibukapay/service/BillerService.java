package com.auca.ibukapay.service;

import com.auca.ibukapay.model.BillCategory;
import com.auca.ibukapay.model.Biller;
import com.auca.ibukapay.model.PayCode;
import com.auca.ibukapay.repository.BillCategoryRepository;
import com.auca.ibukapay.repository.BillerRepository;
import com.auca.ibukapay.repository.PayCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BillerService {

    @Autowired
    private BillerRepository billerRepository;

    @Autowired
    private BillCategoryRepository billCategoryRepository;

    @Autowired
    private PayCodeRepository payCodeRepository;

    public String saveBiller(Biller biller) {
        billerRepository.save(biller);
        return "Biller saved successfully";
    }

    public List<Biller> getAllBillers() {
        return billerRepository.findAll();
    }

    public Optional<Biller> getBillerById(UUID id) {
        return billerRepository.findById(id);
    }

    public String updateBiller(UUID id, Biller updated) {
        Optional<Biller> existing = billerRepository.findById(id);
        if (existing.isEmpty()) {
            return "The biller with that id does not exist";
        }
        Biller biller = existing.get();
        biller.setCompanyName(updated.getCompanyName());
        biller.setContactName(updated.getContactName());
        biller.setEmail(updated.getEmail());
        if (updated.getPayCode() != null) {
            biller.setPayCode(updated.getPayCode());
        }
        if (updated.getBillCategories() != null && !updated.getBillCategories().isEmpty()) {
            biller.setBillCategories(updated.getBillCategories());
        }
        billerRepository.save(biller);
        return "Biller updated successfully";
    }

    public String deleteBiller(UUID id) {
        if (!billerRepository.existsById(id)) {
            return "The biller with that id does not exist";
        }
        billerRepository.deleteById(id);
        return "Biller deleted successfully";
    }

    // C1
    public List<Biller> getBillersByBillCategory(String name) {
        return billerRepository.findBillersByBillCategoryName(name);
    }

    // D3: many-to-many, the owner (Biller) is saved
    @Transactional
    public String addBillCategoryToBiller(UUID billerId, UUID billCategoryId) {
        Optional<Biller> billerOptional = billerRepository.findById(billerId);
        if (billerOptional.isEmpty()) {
            return "The biller with that id does not exist";
        }
        Optional<BillCategory> billCategoryOptional = billCategoryRepository.findById(billCategoryId);
        if (billCategoryOptional.isEmpty()) {
            return "That bill category does not exist";
        }
        Biller biller = billerOptional.get();
        BillCategory billCategory = billCategoryOptional.get();
        if (biller.getBillCategories().contains(billCategory)) {
            return "The biller already has that bill category";
        }
        biller.getBillCategories().add(billCategory);
        billerRepository.save(biller);
        return "Bill category added to the biller";
    }

    // D4: move a biller to another pay code
    public String changePayCode(UUID billerId, int codeNumber) {
        Optional<Biller> billerOptional = billerRepository.findById(billerId);
        if (billerOptional.isEmpty()) {
            return "The biller with that id does not exist";
        }
        Optional<PayCode> payCodeOptional = payCodeRepository.findByCodeNumber(codeNumber);
        if (payCodeOptional.isEmpty()) {
            return "The pay code with that codeNumber does not exist";
        }
        Biller biller = billerOptional.get();
        PayCode payCode = payCodeOptional.get();
        boolean alreadyHis = biller.getPayCode() != null && biller.getPayCode().getId().equals(payCode.getId());
        if (!alreadyHis && billerRepository.existsByPayCode(payCode)) {
            return "That pay code is taken by another biller";
        }
        biller.setPayCode(payCode);
        billerRepository.save(biller);
        return "Pay code changed successfully";
    }
}
