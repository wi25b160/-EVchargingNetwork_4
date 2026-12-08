package org.example;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class ChargingStation {

    private final String id;
    private String name;
    private String location;
    private final Map<ChargingMode, StationTariff> tariffs = new EnumMap<>(ChargingMode.class);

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

    public Optional<StationTariff> getTariff(ChargingMode mode) {
        return Optional.ofNullable(tariffs.get(Objects.requireNonNull(mode)));
    }

    public void edit(String name, String location) {
        String validName = requireText(name, "Station name");
        String validLocation = requireText(location, "Station location");
        this.name = validName;
        this.location = validLocation;
    }

    public void applyTariff(ChargingMode mode, StationTariff tariff) {
        tariffs.put(Objects.requireNonNull(mode), Objects.requireNonNull(tariff));
    }

    private static String requireText(String value, String label) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " is required");
        }
        return value.strip();
    }
}
