package com.auca.ibukapay.service;

import com.auca.ibukapay.model.Bill;
import com.auca.ibukapay.model.BillStatus;
import com.auca.ibukapay.repository.BillRepository;
import com.auca.ibukapay.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    // A2 + D1: safe saving
    public String saveBill(Bill bill) {
        if (bill.getDueDate().isBefore(LocalDate.now())) {
            return "Bill date cannot be in the past";
        }
        if (billRepository.existsByBillerAndDueDateAndStatusNot(bill.getBiller(), bill.getDueDate(), BillStatus.VOIDED)) {
            return "Biller already has a bill due on that date";
        }
        bill.setStatus(BillStatus.UPCOMING);
        billRepository.save(bill);
        return "Bill saved successfully";
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Optional<Bill> getBillById(UUID id) {
        return billRepository.findById(id);
    }

    // A2 + D2: the general update no longer changes the status
    public String updateBill(UUID id, Bill updated) {
        Optional<Bill> existing = billRepository.findById(id);
        if (existing.isEmpty()) {
            return "The bill with that id does not exist";
        }
        Bill bill = existing.get();
        bill.setDueDate(updated.getDueDate());
        bill.setReference(updated.getReference());
        bill.setAmount(updated.getAmount());
        if (updated.getSubscriber() != null) {
            bill.setSubscriber(updated.getSubscriber());
        }
        if (updated.getBiller() != null) {
            bill.setBiller(updated.getBiller());
        }
        billRepository.save(bill);
        return "Bill updated successfully";
    }

    // A2 + E3: a bill that has payments can no longer be deleted
    public String deleteBill(UUID id) {
        Optional<Bill> existing = billRepository.findById(id);
        if (existing.isEmpty()) {
            return "The bill with that id does not exist";
        }
        if (paymentRepository.existsByBill(existing.get())) {
            return "That bill has payments, delete them first";
        }
        billRepository.deleteById(id);
        return "Bill deleted successfully";
    }

    // B2
    public List<Bill> getBillsByStatus(BillStatus status) {
        return billRepository.findByStatusOrderByDueDateAsc(status);
    }

    // B3
    public List<Bill> getBillsBetween(LocalDate start, LocalDate end) {
        return billRepository.findByDueDateBetweenOrderByDueDateAsc(start, end);
    }

    // D2: status flow
    public String updateStatus(UUID id, BillStatus newStatus) {
        Optional<Bill> existing = billRepository.findById(id);
        if (existing.isEmpty()) {
            return "The bill with that id does not exist";
        }
        Bill bill = existing.get();
        BillStatus current = bill.getStatus();
        boolean allowed = false;
        if (current == BillStatus.UPCOMING) {
            allowed = newStatus == BillStatus.DUE || newStatus == BillStatus.VOIDED;
        } else if (current == BillStatus.DUE) {
            allowed = newStatus == BillStatus.PAID || newStatus == BillStatus.VOIDED;
        }
        if (!allowed) {
            return "Cannot change status from " + current + " to " + newStatus;
        }
        bill.setStatus(newStatus);
        billRepository.save(bill);
        return "Bill status updated successfully";
    }

    // F1
    public List<Object[]> getBillsPerStatus() {
        return billRepository.countBillsByStatus();
    }

    // F2
    @Transactional
    public String cancelDay(UUID billerId, LocalDate date) {
        int count = billRepository.cancelBillsOfBillerOnDate(billerId, date, BillStatus.VOIDED, BillStatus.PAID);
        return count + " bills cancelled";
    }

    // Bonus: page by page
    public Page<Bill> getBillsPage(Pageable pageable) {
        return billRepository.findAll(pageable);
    }
}
