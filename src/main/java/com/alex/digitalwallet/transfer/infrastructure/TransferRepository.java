package com.alex.digitalwallet.transfer.infrastructure;

import com.alex.digitalwallet.transfer.domain.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransferRepository extends JpaRepository<Transfer, UUID> {
}
