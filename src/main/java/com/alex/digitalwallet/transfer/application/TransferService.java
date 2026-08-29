package com.alex.digitalwallet.transfer.application;

import com.alex.digitalwallet.common.domain.Money;
import com.alex.digitalwallet.ledger.infrastructure.LedgerAccountRepository;
import com.alex.digitalwallet.ledger.infrastructure.LedgerEntryRepository;
import com.alex.digitalwallet.ledger.infrastructure.LedgerTransactionRepository;
import com.alex.digitalwallet.transfer.infrastructure.TransferRepository;
import com.alex.digitalwallet.wallet.infrastructure.WalletRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TransferService {

    private final WalletRepository walletRepository;
    private final LedgerAccountRepository ledgerAccountRepository;
    private final LedgerTransactionRepository ledgerTransactionRepository;
    private final LedgerEntryRepository ledgerEntryRepository;
    private final TransferRepository transferRepository;


    public TransferService(WalletRepository walletRepository, LedgerAccountRepository ledgerAccountRepository, LedgerTransactionRepository ledgerTransactionRepository, LedgerEntryRepository ledgerEntryRepository, TransferRepository transferRepository) {
        this.walletRepository = walletRepository;
        this.ledgerAccountRepository = ledgerAccountRepository;
        this.ledgerTransactionRepository = ledgerTransactionRepository;
        this.ledgerEntryRepository = ledgerEntryRepository;
        this.transferRepository = transferRepository;
    }

    @Transactional
    public UUID transfer(
            UUID sourceWalletId,
            UUID destinationWalletId,
            Money money){
        throw new UnsupportedOperationException(
                "Transfer implementation will be implemented in Day 2"
        );
    }
}
