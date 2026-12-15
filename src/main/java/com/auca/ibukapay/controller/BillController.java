package com.auca.ibukapay.controller;

import com.auca.ibukapay.model.Bill;
import com.auca.ibukapay.model.BillStatus;
import com.auca.ibukapay.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    @Autowired
    private BillService billService;

    // A2 + D1
    @PostMapping("/save")
    public ResponseEntity<String> saveBill(@RequestBody Bill bill) {
        String message = billService.saveBill(bill);
        if (message.equals("Bill saved successfully")) {
            return new ResponseEntity<>(message, HttpStatus.CREATED);
        } else if (message.equals("Bill date cannot be in the past")) {
            return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>(message, HttpStatus.CONFLICT);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Bill>> getAllBills() {
        return new ResponseEntity<>(billService.getAllBills(), HttpStatus.OK);
    }

    // B2
    @GetMapping("/by-status")
    public ResponseEntity<List<Bill>> getBillsByStatus(@RequestParam BillStatus status) {
        return new ResponseEntity<>(billService.getBillsByStatus(status), HttpStatus.OK);
    }

    // B3: the Strings are parsed into LocalDate here in the controller
    @GetMapping("/between")
    public ResponseEntity<List<Bill>> getBillsBetween(@RequestParam String start, @RequestParam String end) {
        LocalDate startDate = LocalDate.parse(start);
        LocalDate endDate = LocalDate.parse(end);
        return new ResponseEntity<>(billService.getBillsBetween(startDate, endDate), HttpStatus.OK);
    }

    // F1
    @GetMapping("/stats/by-status")
    public ResponseEntity<List<Object[]>> getBillsPerStatus() {
        return new ResponseEntity<>(billService.getBillsPerStatus(), HttpStatus.OK);
    }

    // Bonus: Pageable built in the controller from the three parameters
    @GetMapping("/page")
    public ResponseEntity<Page<Bill>> getBillsPage(@RequestParam(defaultValue = "0") int page,
                                                   @RequestParam(defaultValue = "5") int size,
                                                   @RequestParam(defaultValue = "dueDate,desc") String sort) {
        String[] sortParts = sort.split(",");
        String field = sortParts[0];
        Sort.Direction direction = Sort.Direction.ASC;
        if (sortParts.length > 1 && sortParts[1].equalsIgnoreCase("desc")) {
            direction = Sort.Direction.DESC;
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, field));
        return new ResponseEntity<>(billService.getBillsPage(pageable), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBillById(@PathVariable UUID id) {
        Optional<Bill> bill = billService.getBillById(id);
        if (bill.isPresent()) {
            return new ResponseEntity<>(bill.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The bill with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateBill(@PathVariable UUID id, @RequestBody Bill bill) {
        String message = billService.updateBill(id, bill);
        if (message.equals("Bill updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    // A2 + E3
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteBill(@PathVariable UUID id) {
        String message = billService.deleteBill(id);
        if (message.equals("Bill deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else if (message.equals("That bill has payments, delete them first")) {
            return new ResponseEntity<>(message, HttpStatus.CONFLICT);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    // D2
    @PatchMapping("/{id}/status")
    public ResponseEntity<String> updateStatus(@PathVariable UUID id, @RequestParam BillStatus status) {
        String message = billService.updateStatus(id, status);
        if (message.equals("Bill status updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else if (message.startsWith("Cannot change status")) {
            return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    // F2
    @PatchMapping("/cancel-day")
    public ResponseEntity<String> cancelDay(@RequestParam UUID billerId, @RequestParam String date) {
        LocalDate day = LocalDate.parse(date);
        String message = billService.cancelDay(billerId, day);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}
