Feature: User SignUp
Scenario: Successful user sign-up
Given the user is on the SignUp page
When the user enters valid registration details
And clicks the SignUp button
Then the user should be registered successfully and registration message should be visible