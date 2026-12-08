package org.example;

import io.cucumber.java.en.*;
import static org.assertj.core.api.Assertions.*;

public class ChargingPointSteps {
    private final ChargingPointManager manager = new ChargingPointManager();
    private ChargingPoint selected;
    private Throwable error;

    @Given("station {string} has {int} charging points")
    public void seed(String station, int count) {
        for (int i = 1; i <= count; i++) {
            manager.add(station, "P" + i, "Bay " + i, ChargingMode.AC);
        }
    }

    @Given("point {string} at station {string} has status {word}")
    @When("the operator sets point {string} at station {string} to {word}")
    public void setStatus(String point, String station, String status) {
        manager.setStatus(station, point, ChargingPointStatus.valueOf(status));
    }

    @When("the operator adds point {string} at station {string} in mode {word}")
    public void add(String point, String station, String mode) {
        error = catchThrowable(() -> manager.add(station, point, "New bay", ChargingMode.valueOf(mode)));
    }

    @When("the operator renames point {string} at station {string} to {string}")
    public void rename(String point, String station, String label) {
        error = catchThrowable(() -> manager.edit(station, point, label));
    }

    @When("the operator sets the mode of point {string} at station {string} to {word}")
    public void setMode(String point, String station, String mode) {
        manager.setMode(station, point, ChargingMode.valueOf(mode));
    }

    @When("the customer selects point {string} at station {string} in mode {word}")
    public void select(String point, String station, String mode) {
        error = catchThrowable(() -> selected = manager.selectAvailable(station, point, ChargingMode.valueOf(mode)));
    }

    @Then("station {string} has exactly {int} charging points")
    public void count(String station, int count) {
        assertThat(manager.list(station)).hasSize(count);
    }

    @Then("point {string} at station {string} has label {string}")
    public void label(String point, String station, String label) {
        assertThat(manager.get(station, point).label()).isEqualTo(label);
    }

    @Then("point {string} at station {string} has mode {word}")
    public void mode(String point, String station, String mode) {
        assertThat(manager.get(station, point).mode()).isEqualTo(ChargingMode.valueOf(mode));
    }

    @Then("the station {string} overview shows point {string} as {word}")
    public void status(String station, String point, String status) {
        assertThat(manager.list(station)).filteredOn(entry -> entry.id().equals(point))
                .singleElement().extracting(ChargingPoint::status).isEqualTo(ChargingPointStatus.valueOf(status));
    }

    @Then("the duplicate is rejected")
    public void duplicate() {
        assertThat(error).isInstanceOf(IllegalArgumentException.class);
    }

    @Then("the unknown point is rejected")
    public void unknown() {
        assertThat(error).isInstanceOf(java.util.NoSuchElementException.class);
    }

    @Then("point {string} is selected")
    public void selected(String point) {
        assertThat(error).isNull();
        assertThat(selected).isNotNull();
        assertThat(selected.id()).isEqualTo(point);
    }

    @Then("the selection is rejected")
    public void rejected() {
        assertThat(error).isInstanceOf(IllegalStateException.class);
        assertThat(selected).isNull();
    }
}
