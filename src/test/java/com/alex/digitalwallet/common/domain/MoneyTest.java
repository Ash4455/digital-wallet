package com.alex.digitalwallet.common.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MoneyTest {

    @Test
    void shouldCreateMoney() {
        Money money = Money.ofMinor(
                1025,
                "USD"
        );

        assertEquals(
                1025,
                money.minorUnits()
        );

        assertEquals("USD", money.currencyCode());
    }

    @Test
    void shouldAddMoneyWithSameCurrency() {
        Money first = Money.ofMinor(1000, "USD");
        Money second = Money.ofMinor(500, "USD");

        Money result = first.add(second);
        assertEquals(1500, result.minorUnits());
    }

    @Test
    void shouldRejectNegativeMoney() {
        assertThrows(
                IllegalArgumentException.class,
                () ->
                        Money.ofMinor(
                                -100,
                                "USD"
                        )
        );
    }

    @Test
    void shouldRejectDifferentCurrencyAddition() {
        Money usd = Money.ofMinor(100, "USD");
        Money jpy = Money.ofMinor(100, "JPY");
        assertThrows(IllegalArgumentException.class, () -> usd.add(jpy));
    }

    @Test
    void shouldRejectSubtractingMoreThanAvailable() {
        Money balance = Money.ofMinor(500, "USD");
        Money amount = Money.ofMinor(600, "USD");
        assertThrows(IllegalArgumentException.class, () -> balance.substract(amount));
    }
}
