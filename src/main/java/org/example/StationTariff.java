package org.example;

import java.math.BigDecimal;
import java.util.Objects;

/** Energy rate in EUR per kWh and time rate in EUR per minute. */
public record StationTariff(BigDecimal energyRate, BigDecimal timeRate) {

    public StationTariff {
        requireNonNegative(energyRate, "Energy rate");
        requireNonNegative(timeRate, "Time rate");
    }

    private static void requireNonNegative(BigDecimal rate, String label) {
        Objects.requireNonNull(rate, label + " is required");
        if (rate.signum() < 0) {
            throw new IllegalArgumentException(label + " must be non-negative");
        }
    }
}
