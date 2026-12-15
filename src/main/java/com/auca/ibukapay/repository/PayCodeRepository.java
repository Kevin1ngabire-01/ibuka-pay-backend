package com.auca.ibukapay.repository;

import com.auca.ibukapay.model.PayCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PayCodeRepository extends JpaRepository<PayCode, UUID> {

    // C2: JPQL (NOT EXISTS subquery) - pay codes that no biller occupies
    @Query("SELECT l FROM PayCode l WHERE NOT EXISTS (SELECT p FROM Biller p WHERE p.payCode = l) ORDER BY l.codeNumber")
    List<PayCode> findFreePayCodes();

    // D4: DERIVED
    Optional<PayCode> findByCodeNumber(int codeNumber);
}
