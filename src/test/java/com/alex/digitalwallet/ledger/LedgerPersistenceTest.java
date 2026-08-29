package com.alex.digitalwallet.ledger;

import com.alex.digitalwallet.common.domain.Money;
import com.alex.digitalwallet.ledger.domain.EntryDirection;
import com.alex.digitalwallet.ledger.domain.LedgerAccount;
import com.alex.digitalwallet.ledger.domain.LedgerEntry;
import com.alex.digitalwallet.ledger.domain.LedgerTransaction;
import com.alex.digitalwallet.ledger.infrastructure.LedgerAccountRepository;
import com.alex.digitalwallet.ledger.infrastructure.LedgerEntryRepository;
import com.alex.digitalwallet.ledger.infrastructure.LedgerTransactionRepository;
import com.alex.digitalwallet.support.PostgresTestConfiguration;
import com.alex.digitalwallet.wallet.domain.Wallet;
import com.alex.digitalwallet.wallet.infrastructure.WalletRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.testcontainers.shaded.org.checkerframework.framework.qual.PostconditionAnnotation;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Import(PostgresTestConfiguration.class)
public class LedgerPersistenceTest {
    @Autowired
    private WalletRepository walletRepository;
    @Autowired
    private LedgerAccountRepository ledgerAccountRepository;
    @Autowired
    private LedgerTransactionRepository ledgerTransactionRepository;
    @Autowired
    private LedgerEntryRepository ledgerEntryRepository;

    @Test
    void shouldPersistBalancedLedgerEntries() {
        Wallet alice = walletRepository.save(new Wallet(UUID.randomUUID()));
        Wallet bob = walletRepository.save(new Wallet(UUID.randomUUID()));

        LedgerAccount aliceAccount = ledgerAccountRepository.save(new LedgerAccount(alice.getId(), "USD"));
        LedgerAccount bobAccount = ledgerAccountRepository.save(new LedgerAccount(bob.getId(), "USD"));

        UUID transferId = UUID.randomUUID();

        LedgerTransaction transaction = ledgerTransactionRepository.save(
                new LedgerTransaction(
                        "TRANSFER",
                        transferId
                )
        );

        Money amount = Money.ofMinor(1000, "USD");
        LedgerEntry debit = new LedgerEntry(transaction.getId(), aliceAccount.getId(), EntryDirection.DEBIT, amount);
        LedgerEntry credit = new LedgerEntry(transaction.getId(), bobAccount.getId(), EntryDirection.CREDIT, amount);
        ledgerEntryRepository.save(debit);
        ledgerEntryRepository.save(credit);

        var entries = ledgerEntryRepository.findAllByLedgerTransactionId(transaction.getId());

        assertEquals(2, entries.size());

        long debitTotal = entries.stream()
                .filter(entry -> entry.getDirection() == EntryDirection.DEBIT)
                .mapToLong(LedgerEntry::getAmountMinor)
                .sum();

        long creditTotal = entries.stream()
                .filter(entry -> entry.getDirection() == EntryDirection.CREDIT)
                .mapToLong(LedgerEntry::getAmountMinor)
                .sum();

        assertEquals(debitTotal, creditTotal);
    }
}
