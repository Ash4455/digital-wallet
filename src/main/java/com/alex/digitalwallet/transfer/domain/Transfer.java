package com.alex.digitalwallet.transfer.domain;

import com.alex.digitalwallet.common.domain.Money;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Entity
@Getter
@Table(name = "transfer")
public class Transfer {

    @Id
    private UUID id;

    @Column(name = "source_wallet_id", nullable = false)
    private UUID sourceWalletId;

    @Column(name = "destination_wallet_id", nullable = false)
    private UUID destinationWalletId;

    @Column(name = "amount_minor", nullable = false)
    private long amountMinor;

    @Column(nullable = false, length = 3)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransferStatus status;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "completed_at")
    private Instant completedAt;

    protected Transfer() {
    }

    public Transfer(
            UUID sourceWalletId,
            UUID destinationWalletId,
            Money money
    ) {
        this.sourceWalletId = Objects.requireNonNull(sourceWalletId, "Source wallet id cannot be null");
        this.destinationWalletId = Objects.requireNonNull(destinationWalletId, "Destination wallet id cannot be null");
        Objects.requireNonNull(money, "Money cannot be null");
        if(sourceWalletId.equals(destinationWalletId)){
            throw new IllegalArgumentException("Source and destination wallet cannot be the same");
        }

        if(money.minorUnits() <= 0){
            throw new IllegalArgumentException("Transfer amount must be greater than zero");
        }

        this.id = UUID.randomUUID();
        this.amountMinor = money.minorUnits();
        this.currency = money.currencyCode();
        this.status = TransferStatus.CREATED;
        this.createdAt = Instant.now();
    }
}
