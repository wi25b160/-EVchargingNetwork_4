Feature: Manage Network

  Background:
    Given station "S1" has 2 charging points

  @O02.1
  Scenario: Add a charging point to a station
    When the operator adds point "P3" at station "S1" in mode DC
    Then station "S1" has exactly 3 charging points
    And point "P3" at station "S1" has mode DC

  @O02.1
  Scenario: Reject a duplicate point ID at the same station
    When the operator adds point "P1" at station "S1" in mode DC
    Then the duplicate is rejected
    And station "S1" has exactly 2 charging points
    And point "P1" at station "S1" has mode AC

  @O02.2
  Scenario: Edit the label of an existing point
    When the operator renames point "P1" at station "S1" to "Entrance bay"
    Then point "P1" at station "S1" has label "Entrance bay"
    And point "P2" at station "S1" has label "Bay 2"

  @O02.2
  Scenario: Reject edits to an unknown point
    When the operator renames point "P9" at station "S1" to "Entrance bay"
    Then the unknown point is rejected
    And station "S1" has exactly 2 charging points

  @O02.3
  Scenario Outline: Configure either charging mode
    When the operator sets the mode of point "P1" at station "S1" to <mode>
    Then point "P1" at station "S1" has mode <mode>

    Examples:
      | mode |
      | DC   |
      | AC   |

  @O03.1
  Scenario Outline: Update the operational status shown for a point
    Given point "P1" at station "S1" has status OCCUPIED
    When the operator sets point "P1" at station "S1" to <status>
    Then the station "S1" overview shows point "P1" as <status>

    Examples:
      | status       |
      | OUT_OF_ORDER |
      | AVAILABLE    |
