Feature: Flight Search
  Scenario: Search for available flights
    Given the user is on the flight search page
    When the user searches for a flight from "Bangalore" to "Chennai"
    Then available flights should be displayed