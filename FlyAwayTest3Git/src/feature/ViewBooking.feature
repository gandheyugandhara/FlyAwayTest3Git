Feature: View Bookings

  Scenario: View existing bookings
    Given the user is logged in
    When the user navigates to the My Bookings page
    Then all past and upcoming bookings should be displayed