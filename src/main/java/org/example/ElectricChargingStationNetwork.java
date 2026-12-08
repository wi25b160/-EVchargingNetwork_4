package org.example;

public class ElectricChargingStationNetwork {
    public static void main(String[] args) {
        var manager = new ChargingPointManager();
        for (int station = 1; station <= 10; station++) {
            for (int point = 1; point <= 2 + (station - 1) % 4; point++) {
                manager.add("S" + station, "P" + point, "Bay " + point, ChargingMode.AC);
            }
        }
        manager.edit("S1", "P1", "Entrance bay");
        manager.setMode("S1", "P1", ChargingMode.DC);
        manager.setStatus("S1", "P2", ChargingPointStatus.OUT_OF_ORDER);
        System.out.println("Station S1: " + manager.list("S1"));
        System.out.println("Selected: " + manager.selectAvailable("S1", "P1", ChargingMode.DC));
    }
}
