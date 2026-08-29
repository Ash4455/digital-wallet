package com.alex.digitalwallet.ledger.domain;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.Instant;
import java.util.Currency;
import java.util.Objects;
import java.util.UUID;

@Entity
@Getter
@Table(
        name = "ledger_account",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_ledger_account_wallet_currency",
                        columnNames = {
                                "wallet_id",
                                "currency"
                        }
                )
        }
)
public class LedgerAccount {
    @Id
    private UUID id;

    @Column(name = "wallet_id", nullable = false)
    private UUID walletId;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false)
    private AccountType accountType;

    @Column(nullable = false, length = 3)
    private String currency;

    @Column(name = "balance_minor", nullable = false)
    private long balanceMinor;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected LedgerAccount() {

    }

    public LedgerAccount(
        UUID walletId,
        String currencyCode
    ){
        this.id = UUID.randomUUID();
        this.walletId = Objects.requireNonNull(
                walletId,
                "Wallet id cannot be null"
        );
        Currency currency1 = Currency.getInstance(Objects.requireNonNull(currencyCode, "Currency cannot be null").toUpperCase());
        this.accountType = AccountType.LIABILITY;
        this.currency = currency1.getCurrencyCode();
        this.balanceMinor = 0;
        this.createdAt = Instant.now();
    }
}
