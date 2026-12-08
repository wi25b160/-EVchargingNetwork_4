package org.example;

import java.math.BigDecimal;

public class ElectricChargingStationNetwork {
    public static void main(String[] args) {
        var stations = new ChargingStationManager();
        var points = new ChargingPointManager(stations);
        var customers = new CustomerManager();

        for (int i = 1; i <= 10; i++) {
            String id = "CS-%02d".formatted(i);
            stations.createStation(id, "Station " + i, "Vienna");
            stations.applyTariff(id, ChargingMode.AC, new StationTariff(new BigDecimal("0.39"), new BigDecimal("0.05")));
            stations.applyTariff(id, ChargingMode.DC, new StationTariff(new BigDecimal("0.59"), new BigDecimal("0.08")));
            for (int p = 1; p <= 2 + (i - 1) % 4; p++) {
                points.add(id, "P" + p, "Bay " + p, p == 1 ? ChargingMode.DC : ChargingMode.AC);
            }
        }

        for (int i = 1; i <= 5; i++) {
            customers.registerCustomer("customer" + i + "@example.com");
        }

        stations.editStation("CS-01", "Central Station", "Vienna");
        points.edit("CS-01", "P1", "Entrance bay");
        points.setStatus("CS-01", "P2", ChargingPointStatus.OUT_OF_ORDER);

        for (ChargingStation station : stations.getStations()) {
            System.out.printf("%s %s (%s): %d charging points%n", station.getId(), station.getName(),
                    station.getLocation(), points.list(station.getId()).size());
        }

        Customer customer = customers.findCustomer("customer1@example.com");
        customer.getPrepaidAccount().topUp(new BigDecimal("50.00"));
        ChargingPoint selected = points.selectAvailable("CS-01", "P1", ChargingMode.DC);
        System.out.printf("%d customers; %s: EUR %s prepaid%n", customers.getCustomers().size(),
                customer.getEmail(), customer.getPrepaidAccount().getBalance());
        System.out.printf("Selected %s at CS-01, rate: %s%n", selected, points.tariffFor("CS-01", selected.id()));
    }
}
