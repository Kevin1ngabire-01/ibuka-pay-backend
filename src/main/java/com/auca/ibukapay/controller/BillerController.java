package com.auca.ibukapay.controller;

import com.auca.ibukapay.model.Biller;
import com.auca.ibukapay.service.BillerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/billers")
public class BillerController {

    @Autowired
    private BillerService billerService;

    @PostMapping("/save")
    public ResponseEntity<String> saveBiller(@RequestBody Biller biller) {
        String message = billerService.saveBiller(biller);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Biller>> getAllBillers() {
        return new ResponseEntity<>(billerService.getAllBillers(), HttpStatus.OK);
    }

    // C1
    @GetMapping("/by-bill-category")
    public ResponseEntity<List<Biller>> getBillersByBillCategory(@RequestParam String name) {
        return new ResponseEntity<>(billerService.getBillersByBillCategory(name), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBillerById(@PathVariable UUID id) {
        Optional<Biller> biller = billerService.getBillerById(id);
        if (biller.isPresent()) {
            return new ResponseEntity<>(biller.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The biller with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateBiller(@PathVariable UUID id, @RequestBody Biller biller) {
        String message = billerService.updateBiller(id, biller);
        if (message.equals("Biller updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteBiller(@PathVariable UUID id) {
        String message = billerService.deleteBiller(id);
        if (message.equals("Biller deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    // D3
    @PutMapping("/{billerId}/bill-categories/{billCategoryId}")
    public ResponseEntity<String> addBillCategoryToBiller(@PathVariable UUID billerId,
                                                          @PathVariable UUID billCategoryId) {
        String message = billerService.addBillCategoryToBiller(billerId, billCategoryId);
        if (message.equals("Bill category added to the biller")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else if (message.equals("The biller already has that bill category")) {
            return new ResponseEntity<>(message, HttpStatus.CONFLICT);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    // D4
    @PatchMapping("/{billerId}/pay-code")
    public ResponseEntity<String> changePayCode(@PathVariable UUID billerId, @RequestParam int codeNumber) {
        String message = billerService.changePayCode(billerId, codeNumber);
        if (message.equals("Pay code changed successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else if (message.equals("That pay code is taken by another biller")) {
            return new ResponseEntity<>(message, HttpStatus.CONFLICT);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }
}
