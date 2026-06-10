Feature: Login Functionality

Scenario Outline: Login validation

  Given user launches application
  When user logs in with username "<username>" and password "<password>"
  Then login result should be "<result>"

Examples:
  | username | password      | result  |
  | student  | Password123   | success |
  | student  | wrongpassword | failure |
  | wrong    | Password123   | failure |
  | wrong    | wrongpassword | failure |