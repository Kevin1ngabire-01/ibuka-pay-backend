package com.auca.ibukapay.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "biller")
public class Biller {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String companyName;

    private String contactName;

    private String email;

    @ManyToOne
    @JoinColumn(name = "pay_code_id", nullable = true)
    private PayCode payCode;

    @ManyToMany
    @JoinTable(
            name = "biller_bill_category",
            joinColumns = @JoinColumn(name = "biller_id"),
            inverseJoinColumns = @JoinColumn(name = "bill_category_id")
    )
    private List<BillCategory> billCategories = new ArrayList<>();

    public Biller() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public PayCode getPayCode() {
        return payCode;
    }

    public void setPayCode(PayCode payCode) {
        this.payCode = payCode;
    }

    public List<BillCategory> getBillCategories() {
        return billCategories;
    }

    public void setBillCategories(List<BillCategory> billCategories) {
        this.billCategories = billCategories;
    }
}
