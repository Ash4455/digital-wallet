package com.alex.digitalwallet.common.domain;

import java.util.Currency;
import java.util.Objects;

public record Money(
        long minorUnits,
        Currency currency
) {
    public Money {
        if (minorUnits < 0) {
            throw new IllegalArgumentException("Money cannot be negative");
        }

        Objects.requireNonNull(currency, "Currency cannot be null");
    }

    public static Money ofMinor(
            long minorUnits,
            String currencyCode
    ) {
        Objects.requireNonNull(
                currencyCode,
                "Currency code cannot be null"
        );
        return new Money(
                minorUnits,
                Currency.getInstance(currencyCode.toUpperCase()
                )
        );
    }

    public Money add(Money other){
        validateSameCurrency(other);
        return new Money(
                Math.addExact(
                        minorUnits,
                        other.minorUnits
                ),
                currency
        );
    }

    public Money substract(Money other){
        validateSameCurrency(other);
        long result = Math.subtractExact(
                minorUnits,
                other.minorUnits
        );

        if(result < 0){
            throw new IllegalArgumentException("Insufficient amount");
        }

        return new Money(result, currency);
    }

    public boolean isZero(){
        return minorUnits == 0;
    }

    public String currencyCode(){
        return currency.getCurrencyCode();
    }

    public void validateSameCurrency(Money other){
        Objects.requireNonNull(other,"Money cannot be null");
        if(!currency.equals(other.currency)){
            throw new IllegalArgumentException(
                    "Currency mismatch: "
                    + currency.getCurrencyCode()
                    + " vs "
                    + other.currency.getCurrencyCode()
            );
        }
    }
}
