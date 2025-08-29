Feature: User Login failed
 Scenario: Failed login on FlyAway
 Given the user is on the FlyAway Login page
 When the user enters invalid FlyAway credentials
 And clicks the Login button on FlyAway
 Then the user should not be redirected to the dashboard