Feature: Find Charging Option

  @C04.1
  Scenario Outline: The customer sees the points for each station
    Given station "<station>" has <count> charging points
    Then station "<station>" has exactly <count> charging points
    And the station "<station>" overview shows point "P1" as AVAILABLE

    Examples:
      | station | count |
      | S1      | 2     |
      | S2      | 3     |
      | S3      | 4     |
      | S4      | 5     |
      | S5      | 2     |
      | S6      | 3     |
      | S7      | 4     |
      | S8      | 5     |
      | S9      | 2     |
      | S10     | 3     |

  @C04.2
  Scenario: Select an available point of the requested mode
    Given station "S1" has 2 charging points
    When the customer selects point "P1" at station "S1" in mode AC
    Then point "P1" is selected
    And the station "S1" overview shows point "P1" as AVAILABLE

  @C04.2
  Scenario Outline: Reject a point that is unavailable or uses a different mode
    Given station "S1" has 2 charging points
    And point "P1" at station "S1" has status <status>
    When the customer selects point "P1" at station "S1" in mode <mode>
    Then the selection is rejected
    And the station "S1" overview shows point "P1" as <status>

    Examples:
      | status       | mode |
      | OCCUPIED     | AC   |
      | OUT_OF_ORDER | AC   |
      | AVAILABLE    | DC   |
