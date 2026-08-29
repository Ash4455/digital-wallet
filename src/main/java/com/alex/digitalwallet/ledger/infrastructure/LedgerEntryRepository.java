package com.alex.digitalwallet.ledger.infrastructure;

import com.alex.digitalwallet.ledger.domain.LedgerEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LedgerEntryRepository extends JpaRepository<LedgerEntry, UUID> {

    List<LedgerEntry> findAllByLedgerTransactionId(UUID ledgerTransactionId);

    List<LedgerEntry> findAllByAccountIdOrderByCreatedAtAsc(UUID accountId);
}
