package com.alex.digitalwallet.ledger.domain;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Entity
@Getter
@Table(name = "ledger_transaction")
public class LedgerTransaction {

    @Id
    private UUID id;

    /**
     * Example:
     *
     * TRANSFER
     * DEPOSIT
     * WITHDRAWAL
     * REFUND
     */
    @Column(name = "reference_type", nullable = false, length = 50)
    private String referenceType;

    /**
     * Business transaction id.
     *
     * Example:
     * Transfer.id
     */
    @Column(name = "reference_id", nullable = false)
    private UUID referenceId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LedgerTransactionStatus status;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected LedgerTransaction(){

    }

    public LedgerTransaction(
            String referenceType,
            UUID referenceId
    ){
        this.id = UUID.randomUUID();
        this.referenceType = Objects.requireNonNull(
                referenceType,
                "Reference type cannot be null"
        );

        this.referenceId = Objects.requireNonNull(
                referenceId,
                "Reference id cannot be null"
        );
        this.status = LedgerTransactionStatus.PENDING;
        this.createdAt = Instant.now();
    }



}
