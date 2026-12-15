package com.auca.ibukapay.repository;

import com.auca.ibukapay.model.Biller;
import com.auca.ibukapay.model.PayCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BillerRepository extends JpaRepository<Biller, UUID> {

    // C1: JPQL (JOIN on collection, LOWER) - billers that hold a bill category
    @Query("SELECT DISTINCT b FROM Biller b JOIN b.billCategories c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Biller> findBillersByBillCategoryName(@Param("name") String name);

    // D4: DERIVED
    boolean existsByPayCode(PayCode payCode);
}
