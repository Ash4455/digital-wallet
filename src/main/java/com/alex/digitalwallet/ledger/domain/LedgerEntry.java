package com.alex.digitalwallet.ledger.domain;

import com.alex.digitalwallet.common.domain.Money;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Entity
@Getter
@Table(name = "ledger_entry")
public class LedgerEntry {

    @Id
    private UUID id;

    @Column(name = "ledger_transaction_id", nullable = false)
    private UUID ledgerTransactionId;

    @Column(name = "account_id", nullable = false)
    private UUID accountId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EntryDirection direction;

    @Column(name = "amount_minor", nullable = false)
    private long amountMinor;

    @Column(nullable = false, length = 3)
    private String currency;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected LedgerEntry(){

    }

    public LedgerEntry(
            UUID ledgerTransactionId,
            UUID accountId,
            EntryDirection direction,
            Money money
    ){
        Objects.requireNonNull(ledgerTransactionId, "Ledger transaction id cannot be null");
        Objects.requireNonNull(accountId, "Account id cannot be null");
        Objects.requireNonNull(direction, "Direction cannot be null");
        Objects.requireNonNull(money, "Money cannot be null");

        if(money.minorUnits() <= 0){
            throw new IllegalArgumentException(
                    "Ledger entry amount must be greater than zero"
            );
        }
        this.id = UUID.randomUUID();
        this.ledgerTransactionId = ledgerTransactionId;
        this.accountId = accountId;
        this.direction = direction;
        this.amountMinor = money.minorUnits();
        this.currency = money.currencyCode();
        this.createdAt = Instant.now();
    }
}
