Feature: Monitor Network

  @O06.2
  Scenario: The operator sees the individual statuses at one station
    Given station "S1" has 3 charging points
    And point "P2" at station "S1" has status OCCUPIED
    And point "P3" at station "S1" has status OUT_OF_ORDER
    Then the station "S1" overview shows point "P1" as AVAILABLE
    And the station "S1" overview shows point "P2" as OCCUPIED
    And the station "S1" overview shows point "P3" as OUT_OF_ORDER

  @O06.2
  Scenario: Points with the same ID at different stations show their own status
    Given station "S1" has 2 charging points
    And station "S2" has 5 charging points
    And point "P1" at station "S2" has status OUT_OF_ORDER
    Then the station "S1" overview shows point "P1" as AVAILABLE
    And the station "S2" overview shows point "P1" as OUT_OF_ORDER
