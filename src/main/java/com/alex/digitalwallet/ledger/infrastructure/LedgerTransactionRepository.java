package com.alex.digitalwallet.ledger.infrastructure;

import com.alex.digitalwallet.ledger.domain.LedgerTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface LedgerTransactionRepository extends JpaRepository<LedgerTransaction, UUID> {

    Optional<LedgerTransaction> findByReferenceTypeAndReferenceId(String referenceType, UUID referenceId);

}
