Feature: Find Charging Option

  @C04.1
  Scenario Outline: The customer sees the points for each station
    Given station "<station>" has <count> charging points
    Then station "<station>" has exactly <count> charging points
    And the station "<station>" overview shows point "P1" as AVAILABLE

    Examples:
      | station | count |
      | CS-01      | 2     |
      | CS-02      | 3     |
      | CS-03      | 4     |
      | CS-04      | 5     |
      | CS-05      | 2     |
      | CS-06      | 3     |
      | CS-07      | 4     |
      | CS-08      | 5     |
      | CS-09      | 2     |
      | CS-10     | 3     |

  @C04.2
  Scenario: Select an available point of the requested mode
    Given station "CS-01" has 2 charging points
    When the customer selects point "P1" at station "CS-01" in mode AC
    Then point "P1" is selected
    And the station "CS-01" overview shows point "P1" as AVAILABLE

  @C04.2
  Scenario Outline: Reject a point that is unavailable or uses a different mode
    Given station "CS-01" has 2 charging points
    And point "P1" at station "CS-01" has status <status>
    When the customer selects point "P1" at station "CS-01" in mode <mode>
    Then the selection is rejected
    And the station "CS-01" overview shows point "P1" as <status>

    Examples:
      | status       | mode |
      | OCCUPIED     | AC   |
      | OUT_OF_ORDER | AC   |
      | AVAILABLE    | DC   |

  @C04.1
  Scenario: List points across all registered stations
    Given the network has these registered stations and points:
      | station | count |
      | CS-01   | 2     |
      | CS-02   | 3     |
      | CS-03   | 4     |
      | CS-04   | 5     |
      | CS-05   | 2     |
      | CS-06   | 3     |
      | CS-07   | 4     |
      | CS-08   | 5     |
      | CS-09   | 2     |
      | CS-10   | 3     |
    Then all 10 registered stations have between 2 and 5 points
