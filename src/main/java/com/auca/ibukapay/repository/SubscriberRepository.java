package com.auca.ibukapay.repository;

import com.auca.ibukapay.model.Subscriber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SubscriberRepository extends JpaRepository<Subscriber, UUID> {

    // B1: DERIVED (IgnoreCase, OrderBy)
    List<Subscriber> findByLastNameIgnoreCaseOrderByFirstNameAsc(String lastName);

    // C4: JPQL (DISTINCT, path navigation) - subscribers that have a bill with that biller
    @Query("SELECT DISTINCT b.subscriber FROM Bill b WHERE b.biller.id = :billerId")
    List<Subscriber> findSubscribersOfBiller(@Param("billerId") UUID billerId);
}
