Feature: Edit Profile

  Scenario: Edit profile successfully
    Given the user is logged in for FlyAway
    When the user navigates to the Edit Profile page for Flyaway
    And updates the profile details
    And clicks the Update button
    Then the profile should be updated successfully