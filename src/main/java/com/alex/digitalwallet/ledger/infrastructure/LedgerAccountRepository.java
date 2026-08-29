package com.alex.digitalwallet.ledger.infrastructure;

import com.alex.digitalwallet.ledger.domain.LedgerAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface LedgerAccountRepository extends JpaRepository<LedgerAccount, UUID> {

    Optional<LedgerAccount> findByWalletIdAndCurrency(UUID walletId, String currency);
}
