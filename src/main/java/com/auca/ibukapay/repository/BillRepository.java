package com.auca.ibukapay.repository;

import com.auca.ibukapay.model.Bill;
import com.auca.ibukapay.model.BillStatus;
import com.auca.ibukapay.model.Biller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface BillRepository extends JpaRepository<Bill, UUID> {

    // B2: DERIVED (enum parameter, OrderBy)
    List<Bill> findByStatusOrderByDueDateAsc(BillStatus status);

    // B3: DERIVED (Between, inclusive)
    List<Bill> findByDueDateBetweenOrderByDueDateAsc(LocalDate start, LocalDate end);

    // D1: DERIVED (existsBy, And, Not)
    boolean existsByBillerAndDueDateAndStatusNot(Biller biller, LocalDate dueDate, BillStatus status);

    // F1: JPQL (GROUP BY, COUNT)
    @Query("SELECT b.status, COUNT(b) FROM Bill b GROUP BY b.status")
    List<Object[]> countBillsByStatus();

    // F2: JPQL (UPDATE, @Modifying) - one UPDATE query, no Java loop
    @Modifying
    @Query("UPDATE Bill b SET b.status = :voided WHERE b.biller.id = :billerId AND b.dueDate = :date AND b.status <> :paid")
    int cancelBillsOfBillerOnDate(@Param("billerId") UUID billerId,
                                  @Param("date") LocalDate date,
                                  @Param("voided") BillStatus voided,
                                  @Param("paid") BillStatus paid);

    // Bonus dashboard: DERIVED countBy
    long countByDueDate(LocalDate dueDate);

    long countByStatus(BillStatus status);
}
