package com.auca.ibukapay.repository;

import com.auca.ibukapay.model.BillCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BillCategoryRepository extends JpaRepository<BillCategory, UUID> {

    // C3: JPQL (IS EMPTY) - bill categories that no biller holds
    @Query("SELECT c FROM BillCategory c WHERE c.billers IS EMPTY")
    List<BillCategory> findUnusedBillCategories();
}
