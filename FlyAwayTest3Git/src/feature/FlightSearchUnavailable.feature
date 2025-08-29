Feature: Flight Search unavailable

  Scenario: Search for unavailable flights
    Given the user is on the flight search page for unavailable flights
    When the user searches for unavailable flight from "Mumbai" to "Kolkatta"
    Then unavailable flights should not be displayed
