package org.example;

import java.util.Objects;

public record ChargingPoint(String id, String label, ChargingMode mode, ChargingPointStatus status) {
    public ChargingPoint {
        if (id == null || id.isBlank() || label == null || label.isBlank()) {
            throw new IllegalArgumentException("Point ID and label are required");
        }
        Objects.requireNonNull(mode);
        Objects.requireNonNull(status);
    }
}
