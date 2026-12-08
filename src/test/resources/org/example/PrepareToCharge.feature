Feature: Prepare to Charge

  Scenario Outline: Register a new Customer
    Given no Customer exists with email "<email>"
    When a Customer registers with email "<email>"
    Then the Customer should be registered
    And the Account Balance should be 0

    Examples:
      | email                 |
      | customer1@example.com |
      | customer2@example.com |
      | customer3@example.com |
      | customer4@example.com |
      | customer5@example.com |

  Scenario: Register with an existing email
    Given a Customer is registered with email "customer1@example.com"
    When another Customer tries to register with the same email
    Then the registration should be rejected

  Scenario: Successful Top-Up
    Given a Customer has an Account Balance of 0
    When the Customer makes a Top-Up of 50
    Then the Account Balance should be 50

  Scenario: Reject an invalid Top-Up
    Given a Customer has an Account Balance of 50
    When the Customer makes a Top-Up of -10
    Then the Top-Up should be rejected
    And the Account Balance should remain 50

  Scenario: Sufficient prepaid funds
    Given a Customer has an Account Balance of 50
    Then the Customer should have prepaid funds

  Scenario: Insufficient prepaid funds
    Given a Customer has an Account Balance of 0
    Then the Customer should not have prepaid funds