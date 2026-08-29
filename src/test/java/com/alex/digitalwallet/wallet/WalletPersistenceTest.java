package com.alex.digitalwallet.wallet;

import com.alex.digitalwallet.support.PostgresTestConfiguration;
import com.alex.digitalwallet.wallet.domain.Wallet;
import com.alex.digitalwallet.wallet.domain.WalletStatus;
import com.alex.digitalwallet.wallet.infrastructure.WalletRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Import(PostgresTestConfiguration.class)
public class WalletPersistenceTest {

    @Autowired
    private WalletRepository walletRepository;

    @Test
    void shouldPersistWallet(){
        Wallet wallet = new Wallet(UUID.randomUUID());
        walletRepository.save(wallet);
        var result = walletRepository.findById(wallet.getId());
        assertTrue(result.isPresent());
        assertEquals(WalletStatus.ACTIVE, result.get().getStatus());
    }
}
