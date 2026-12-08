package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ChargingStationStepDefinitions {

    private final ChargingStationManager manager = new ChargingStationManager();
    private List<Map<String, String>> registeredStations;
    private List<ChargingStation> listedStations;
    private StationTariff viewedTariff;

    @Given("charging station {string} is registered as {string} in {string}")
    @When("the operator creates charging station {string} named {string} in {string}")
    public void createStation(String id, String name, String location) {
        manager.createStation(id, name, location);
    }

    @When("the operator edits charging station {string} to {string} in {string}")
    public void editStation(String id, String name, String location) {
        manager.editStation(id, name, location);
    }

    @Then("charging station {string} is named {string} and located in {string}")
    public void checkStationDetails(String id, String name, String location) {
        ChargingStation station = manager.findStation(id).orElseThrow();
        assertEquals(id, station.getId());
        assertEquals(name, station.getName());
        assertEquals(location, station.getLocation());
    }

    @Given("charging station {string} has an applied tariff of {string} EUR per kWh and {string} EUR per minute")
    @When("the operator sets charging station {string} to {string} EUR per kWh and {string} EUR per minute")
    public void applyTariff(String id, String energyRate, String timeRate) {
        manager.applyTariff(id, ChargingMode.AC, new StationTariff(new BigDecimal(energyRate), new BigDecimal(timeRate)));
    }

    @Then("charging station {string} has a current tariff of {string} EUR per kWh and {string} EUR per minute")
    public void checkCurrentTariff(String id, String energyRate, String timeRate) {
        checkTariff(manager.findStation(id).orElseThrow(), energyRate, timeRate);
    }

    @Then("charging station {string} has no tariff")
    public void checkNoTariff(String id) {
        assertTrue(manager.findStation(id).orElseThrow().getTariff(ChargingMode.AC).isEmpty());
    }

    @Given("the following charging stations are registered:")
    public void registerSampleStations(DataTable table) {
        registeredStations = table.asMaps();
        for (Map<String, String> row : registeredStations) {
            createStation(row.get("id"), row.get("name"), row.get("location"));
            applyTariff(row.get("id"), row.get("energyRate"), row.get("timeRate"));
        }
    }

    @When("the operator lists the charging stations and station tariffs")
    @When("a customer lists the charging stations and their locations")
    public void listStations() {
        listedStations = manager.getStations();
    }

    @Then("the operator receives all {int} charging stations with their assigned tariffs")
    public void checkListedStationTariffs(int count) {
        assertEquals(count, listedStations.size());
        for (Map<String, String> row : registeredStations) {
            ChargingStation station = findListedStation(row.get("id"));
            checkTariff(station, row.get("energyRate"), row.get("timeRate"));
        }
    }

    @Then("the customer receives all {int} charging stations with their registered names and locations")
    public void checkListedStationLocations(int count) {
        assertEquals(count, listedStations.size());
        for (Map<String, String> row : registeredStations) {
            ChargingStation station = findListedStation(row.get("id"));
            assertEquals(row.get("name"), station.getName());
            assertEquals(row.get("location"), station.getLocation());
        }
    }

    @When("the customer views the current tariff for charging station {string}")
    public void viewCurrentTariff(String id) {
        viewedTariff = manager.findStation(id).orElseThrow().getTariff(ChargingMode.AC).orElseThrow();
    }

    @Then("the customer sees {string} EUR per kWh and {string} EUR per minute")
    public void checkViewedTariff(String energyRate, String timeRate) {
        checkTariffRates(viewedTariff, energyRate, timeRate);
    }

    @When("the operator sets the {word} tariff at {string} to {string} EUR per kWh and {string} EUR per minute")
    public void applyModeTariff(String mode, String id, String energy, String time) {
        manager.applyTariff(id, ChargingMode.valueOf(mode), new StationTariff(new BigDecimal(energy), new BigDecimal(time)));
    }

    @When("the customer views the {word} tariff at {string}")
    public void viewModeTariff(String mode, String id) {
        viewedTariff = manager.requireStation(id).getTariff(ChargingMode.valueOf(mode)).orElseThrow();
    }

    private ChargingStation findListedStation(String id) {
        return listedStations.stream()
                .filter(station -> station.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Station missing from list: " + id));
    }

    private static void checkTariff(ChargingStation station, String energyRate, String timeRate) {
        checkTariffRates(station.getTariff(ChargingMode.AC).orElseThrow(), energyRate, timeRate);
    }

    private static void checkTariffRates(StationTariff tariff, String energyRate, String timeRate) {
        assertEquals(0, new BigDecimal(energyRate).compareTo(tariff.energyRate()));
        assertEquals(0, new BigDecimal(timeRate).compareTo(tariff.timeRate()));
    }
}
