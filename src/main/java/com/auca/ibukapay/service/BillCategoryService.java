package com.auca.ibukapay.service;

import com.auca.ibukapay.model.BillCategory;
import com.auca.ibukapay.repository.BillCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BillCategoryService {

    @Autowired
    private BillCategoryRepository billCategoryRepository;

    public String saveBillCategory(BillCategory billCategory) {
        billCategoryRepository.save(billCategory);
        return "Bill category saved successfully";
    }

    public List<BillCategory> getAllBillCategories() {
        return billCategoryRepository.findAll();
    }

    public Optional<BillCategory> getBillCategoryById(UUID id) {
        return billCategoryRepository.findById(id);
    }

    public String updateBillCategory(UUID id, BillCategory updated) {
        Optional<BillCategory> existing = billCategoryRepository.findById(id);
        if (existing.isEmpty()) {
            return "The bill category with that id does not exist";
        }
        BillCategory billCategory = existing.get();
        billCategory.setName(updated.getName());
        billCategoryRepository.save(billCategory);
        return "Bill category updated successfully";
    }

    public String deleteBillCategory(UUID id) {
        if (!billCategoryRepository.existsById(id)) {
            return "The bill category with that id does not exist";
        }
        billCategoryRepository.deleteById(id);
        return "Bill category deleted successfully";
    }

    // C3
    public List<BillCategory> getUnusedBillCategories() {
        return billCategoryRepository.findUnusedBillCategories();
    }
}
