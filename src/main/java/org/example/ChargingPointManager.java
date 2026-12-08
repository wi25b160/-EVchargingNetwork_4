package org.example;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

public class ChargingPointManager {
    private final Map<String, Map<String, ChargingPoint>> pointsByStation = new LinkedHashMap<>();

    public ChargingPoint add(String stationId, String pointId, String label, ChargingMode mode) {
        if (stationId == null || stationId.isBlank()) {
            throw new IllegalArgumentException("Station ID is required");
        }
        var point = new ChargingPoint(pointId, label, mode, ChargingPointStatus.AVAILABLE);
        var points = pointsByStation.computeIfAbsent(stationId, key -> new LinkedHashMap<>());
        if (points.putIfAbsent(pointId, point) != null) {
            throw new IllegalArgumentException("Charging point already exists at " + stationId);
        }
        return point;
    }

    public List<ChargingPoint> list(String stationId) {
        return List.copyOf(pointsByStation.getOrDefault(stationId, Map.of()).values());
    }

    public ChargingPoint get(String stationId, String pointId) {
        var point = pointsByStation.getOrDefault(stationId, Map.of()).get(pointId);
        if (point == null) {
            throw new NoSuchElementException("Unknown charging point " + stationId + "/" + pointId);
        }
        return point;
    }

    public ChargingPoint edit(String stationId, String pointId, String label) {
        var point = get(stationId, pointId);
        return replace(stationId, new ChargingPoint(pointId, label, point.mode(), point.status()));
    }

    public ChargingPoint setMode(String stationId, String pointId, ChargingMode mode) {
        var point = get(stationId, pointId);
        return replace(stationId, new ChargingPoint(pointId, point.label(), mode, point.status()));
    }

    public ChargingPoint setStatus(String stationId, String pointId, ChargingPointStatus status) {
        var point = get(stationId, pointId);
        return replace(stationId, new ChargingPoint(pointId, point.label(), point.mode(), status));
    }

    public ChargingPoint selectAvailable(String stationId, String pointId, ChargingMode mode) {
        var point = get(stationId, pointId);
        if (point.status() != ChargingPointStatus.AVAILABLE || point.mode() != mode) {
            throw new IllegalStateException("Charging point is not available in " + mode);
        }
        return point;
    }

    private ChargingPoint replace(String stationId, ChargingPoint point) {
        pointsByStation.get(stationId).put(point.id(), point);
        return point;
    }
}
