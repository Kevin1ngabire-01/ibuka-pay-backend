package com.auca.ibukapay.service;

import com.auca.ibukapay.model.BillStatus;
import com.auca.ibukapay.repository.BillRepository;
import com.auca.ibukapay.repository.BillerRepository;
import com.auca.ibukapay.repository.PayCodeRepository;
import com.auca.ibukapay.repository.PaymentRepository;
import com.auca.ibukapay.repository.SubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class DashboardService {

    @Autowired
    private SubscriberRepository subscriberRepository;

    @Autowired
    private BillerRepository billerRepository;

    @Autowired
    private PayCodeRepository payCodeRepository;

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    public Map<String, Long> getSummary() {
        Map<String, Long> summary = new LinkedHashMap<>();
        summary.put("subscribers", subscriberRepository.count());
        summary.put("billers", billerRepository.count());
        summary.put("freePayCodes", (long) payCodeRepository.findFreePayCodes().size());
        summary.put("billsDueToday", billRepository.countByDueDate(LocalDate.now()));
        summary.put("upcoming", billRepository.countByStatus(BillStatus.UPCOMING));
        summary.put("payments", paymentRepository.count());
        return summary;
    }
}
