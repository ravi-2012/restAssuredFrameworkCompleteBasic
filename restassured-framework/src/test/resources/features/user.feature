Feature: User API Test

  Scenario: Create user
    Given I create a new user
    Then the user should be created successfully

  Scenario: Get user by ID
    Given I get user with ID 123
    Then the user details should be returned
