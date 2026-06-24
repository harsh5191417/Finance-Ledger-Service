package com.ledger.repository;

import com.ledger.entity.PurchaseTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

/**
 * Repository interface for {@link PurchaseTransaction} entities.
 * Provides standard CRUD operations and JPA pagination/sorting capabilities
 * by extending {@link JpaRepository}.
 */
@Repository
public interface PurchaseTransactionRepository extends JpaRepository<PurchaseTransaction, UUID> {
    // Spring Data JPA automatically provides implementations for common CRUD operations.
}