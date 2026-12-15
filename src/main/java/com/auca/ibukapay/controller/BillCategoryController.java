package com.auca.ibukapay.controller;

import com.auca.ibukapay.model.BillCategory;
import com.auca.ibukapay.service.BillCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/bill-categories")
public class BillCategoryController {

    @Autowired
    private BillCategoryService billCategoryService;

    @PostMapping("/save")
    public ResponseEntity<String> saveBillCategory(@RequestBody BillCategory billCategory) {
        String message = billCategoryService.saveBillCategory(billCategory);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<BillCategory>> getAllBillCategories() {
        return new ResponseEntity<>(billCategoryService.getAllBillCategories(), HttpStatus.OK);
    }

    // C3
    @GetMapping("/unused")
    public ResponseEntity<List<BillCategory>> getUnusedBillCategories() {
        return new ResponseEntity<>(billCategoryService.getUnusedBillCategories(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBillCategoryById(@PathVariable UUID id) {
        Optional<BillCategory> billCategory = billCategoryService.getBillCategoryById(id);
        if (billCategory.isPresent()) {
            return new ResponseEntity<>(billCategory.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The bill category with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateBillCategory(@PathVariable UUID id, @RequestBody BillCategory billCategory) {
        String message = billCategoryService.updateBillCategory(id, billCategory);
        if (message.equals("Bill category updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteBillCategory(@PathVariable UUID id) {
        String message = billCategoryService.deleteBillCategory(id);
        if (message.equals("Bill category deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }
}
