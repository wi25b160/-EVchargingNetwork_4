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
