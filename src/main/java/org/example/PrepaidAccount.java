package org.example;

import java.math.BigDecimal;

public class PrepaidAccount {

    private BigDecimal balance = BigDecimal.ZERO;

    public BigDecimal getBalance() {
        return balance;
    }

    public void topUp(BigDecimal amount) {
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Top-Up must be positive");
        }

        balance = balance.add(amount);
    }

    public boolean hasPrepaidFunds() {
        return balance.signum() > 0;
    }
}