Feature: FlyAway Flight Booking

  Scenario: Successful booking with payment on FlyAway
    Given the user is logged into FlyAway
    And searches for a flight from "Bangalore" to "Chennai" and click on submit 
    When the user selects a flight in FlyAway and clicked on booked flight with payment
   Then the FlyAway booking confirmation should be displayed
   
