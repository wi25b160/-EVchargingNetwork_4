Feature: Manage Pricing

  Background:
    Given charging station "CS-01" is registered as "Central Station" in "Vienna"

  @O04.1 @O04.2
  Scenario: Set and apply an energy rate and a time rate
    Given charging station "CS-02" is registered as "West Station" in "Vienna"
    When the operator sets charging station "CS-01" to "0.39" EUR per kWh and "0.05" EUR per minute
    Then charging station "CS-01" has a current tariff of "0.39" EUR per kWh and "0.05" EUR per minute
    And charging station "CS-02" has no tariff

  @O05.1
  Scenario: Change both rates of an applied station tariff
    Given charging station "CS-01" has an applied tariff of "0.39" EUR per kWh and "0.05" EUR per minute
    When the operator sets charging station "CS-01" to "0.45" EUR per kWh and "0.08" EUR per minute
    Then charging station "CS-01" has a current tariff of "0.45" EUR per kWh and "0.08" EUR per minute
