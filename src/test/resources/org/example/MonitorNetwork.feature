Feature: Monitor Network

  Background:
    Given the following charging stations are registered:
      | id    | name              | location    | energyRate | timeRate |
      | CS-01 | Central Station   | Vienna      | 0.39       | 0.05     |
      | CS-02 | West Station      | Vienna      | 0.42       | 0.06     |
      | CS-03 | Main Square       | Graz        | 0.37       | 0.04     |
      | CS-04 | Technology Park   | Graz        | 0.45       | 0.08     |
      | CS-05 | Riverside         | Linz        | 0.36       | 0.03     |
      | CS-06 | City Garage       | Salzburg    | 0.46       | 0.06     |
      | CS-07 | Alpine Station    | Innsbruck   | 0.44       | 0.07     |
      | CS-08 | Lakeside          | Klagenfurt  | 0.38       | 0.04     |
      | CS-09 | Market Square     | St. Poelten | 0.40       | 0.05     |
      | CS-10 | Congress Center   | Bregenz     | 0.41       | 0.06     |

  @O06.1
  Scenario: An operator lists charging stations and their tariffs
    When the operator lists the charging stations and station tariffs
    Then the operator receives all 10 charging stations with their assigned tariffs

  @C03.1 @C03.2
  Scenario: A customer lists station locations and checks a current tariff
    When a customer lists the charging stations and their locations
    Then the customer receives all 10 charging stations with their registered names and locations
    When the operator sets charging station "CS-07" to "0.49" EUR per kWh and "0.09" EUR per minute
    When the customer views the current tariff for charging station "CS-07"
    Then the customer sees "0.49" EUR per kWh and "0.09" EUR per minute
