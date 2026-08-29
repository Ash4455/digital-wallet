package com.alex.digitalwallet.wallet.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;


@Entity
@Getter
@Table(name = "wallet")
public class Wallet {

    @Id
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WalletStatus status;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected Wallet(){

    }

    public Wallet(UUID userId){
        this.id = UUID.randomUUID();
        this.userId = Objects.requireNonNull(
                userId,
                "User id cannot be null"
        );
        this.status = WalletStatus.ACTIVE;
        this.createdAt = Instant.now();
    }


}
