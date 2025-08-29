Feature: User Login success
  Scenario: Successful login
    Given the user is on the Login page
    When the user enters valid credentials
    And clicks the Login button
    Then the user should be redirected to the dashboard