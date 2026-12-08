package org.example;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ChargingStationManager {

    private final Map<String, ChargingStation> stations = new LinkedHashMap<>();

    public ChargingStation createStation(String id, String name, String location) {
        ChargingStation station = new ChargingStation(id, name, location);
        if (stations.putIfAbsent(station.getId(), station) != null) {
            throw new IllegalArgumentException("Station ID already exists: " + station.getId());
        }
        return station;
    }

    public void editStation(String id, String name, String location) {
        requireStation(id).edit(name, location);
    }

    public void applyTariff(String id, ChargingMode mode, StationTariff tariff) {
        requireStation(id).applyTariff(mode, tariff);
    }

    public Optional<ChargingStation> findStation(String id) {
        return Optional.ofNullable(stations.get(id));
    }

    public List<ChargingStation> getStations() {
        return List.copyOf(stations.values());
    }

    ChargingStation requireStation(String id) {
        return findStation(id)
                .orElseThrow(() -> new IllegalArgumentException("Unknown station ID: " + id));
    }
}
