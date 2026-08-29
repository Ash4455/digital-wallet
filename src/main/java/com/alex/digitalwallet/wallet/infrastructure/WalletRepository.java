package com.alex.digitalwallet.wallet.infrastructure;

import com.alex.digitalwallet.wallet.domain.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WalletRepository extends JpaRepository<Wallet, UUID> {
}
