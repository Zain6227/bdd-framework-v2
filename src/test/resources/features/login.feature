Feature: Login Functionality

Scenario: Valid login
  Given user launches application
  When user logs in with username "student" and password "Password123"
  Then user should see dashboard

Scenario: Invalid login
  Given user launches application
  When user logs in with username "student" and password "wrongpassword"
  Then error message should be displayed