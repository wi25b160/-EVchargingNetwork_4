package org.example;

import java.util.Objects;
import java.util.Optional;

public class ChargingStation {

    private final String id;
    private String name;
    private String location;
    private StationTariff tariff;

    public ChargingStation(String id, String name, String location) {
        this.id = requireText(id, "Station ID");
        edit(name, location);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public Optional<StationTariff> getTariff() {
        return Optional.ofNullable(tariff);
    }

    public void edit(String name, String location) {
        String validName = requireText(name, "Station name");
        String validLocation = requireText(location, "Station location");
        this.name = validName;
        this.location = validLocation;
    }

    public void applyTariff(StationTariff tariff) {
        this.tariff = Objects.requireNonNull(tariff, "Station tariff is required");
    }

    private static String requireText(String value, String label) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " is required");
        }
        return value.strip();
    }
}
