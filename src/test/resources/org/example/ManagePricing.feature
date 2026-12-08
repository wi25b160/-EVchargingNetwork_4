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

  @O04.1 @O04.2 @O05.1 @C03.2
  Scenario: Update the AC rate while keeping the DC rate
    Given station "CS-10" has 3 charging points
    And the AC tariff at station "CS-10" is "0.39" EUR per kWh and "0.05" EUR per minute
    And the DC tariff at station "CS-10" is "0.59" EUR per kWh and "0.08" EUR per minute
    And the operator sets the mode of point "P3" at station "CS-10" to DC
    When the AC tariff at station "CS-10" is "0.42" EUR per kWh and "0.06" EUR per minute
    Then point "P1" at station "CS-10" uses "0.42" EUR per kWh and "0.06" EUR per minute
    And point "P2" at station "CS-10" uses "0.42" EUR per kWh and "0.06" EUR per minute
    And point "P3" at station "CS-10" uses "0.59" EUR per kWh and "0.08" EUR per minute
