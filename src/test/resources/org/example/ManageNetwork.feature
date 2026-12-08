Feature: Manage Network

  @O01.1 @O01.3
  Scenario: Create a charging station with a name and a location
    When the operator creates charging station "CS-01" named "Central Station" in "Vienna"
    Then charging station "CS-01" is named "Central Station" and located in "Vienna"

  @O01.2 @O01.3
  Scenario: Edit the name and location of an existing station
    Given charging station "CS-01" is registered as "Central Station" in "Vienna"
    When the operator edits charging station "CS-01" to "Central Garage" in "Vienna, Landstrasse"
    Then charging station "CS-01" is named "Central Garage" and located in "Vienna, Landstrasse"

  @O02.1
  Scenario: Add a charging point to a station
    Given station "CS-01" has 2 charging points
    When the operator adds point "P3" at station "CS-01" in mode DC
    Then station "CS-01" has exactly 3 charging points
    And point "P3" at station "CS-01" has mode DC

  @O02.1
  Scenario: Reject a duplicate point ID at the same station
    Given station "CS-01" has 2 charging points
    When the operator adds point "P1" at station "CS-01" in mode DC
    Then the duplicate is rejected
    And station "CS-01" has exactly 2 charging points
    And point "P1" at station "CS-01" has mode AC

  @O02.2
  Scenario: Edit the label of an existing point
    Given station "CS-01" has 2 charging points
    When the operator renames point "P1" at station "CS-01" to "Entrance bay"
    Then point "P1" at station "CS-01" has label "Entrance bay"
    And point "P2" at station "CS-01" has label "Bay 2"

  @O02.2
  Scenario: Reject edits to an unknown point
    Given station "CS-01" has 2 charging points
    When the operator renames point "P9" at station "CS-01" to "Entrance bay"
    Then the unknown point is rejected
    And station "CS-01" has exactly 2 charging points

  @O02.3
  Scenario Outline: Configure either charging mode
    Given station "CS-01" has 2 charging points
    When the operator sets the mode of point "P1" at station "CS-01" to <mode>
    Then point "P1" at station "CS-01" has mode <mode>

    Examples:
      | mode |
      | DC   |
      | AC   |

  @O03.1
  Scenario Outline: Update the operational status shown for a point
    Given station "CS-01" has 2 charging points
    And point "P1" at station "CS-01" has status OCCUPIED
    When the operator sets point "P1" at station "CS-01" to <status>
    Then the station "CS-01" overview shows point "P1" as <status>

    Examples:
      | status       |
      | OUT_OF_ORDER |
      | AVAILABLE    |
  @O02.1
  Scenario: Reject a point for an unregistered station
    When the operator adds point "P1" at station "CS-99" in mode AC
    Then the unknown station is rejected
