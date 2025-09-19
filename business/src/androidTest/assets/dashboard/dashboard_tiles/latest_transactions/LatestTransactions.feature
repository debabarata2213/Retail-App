Feature: Dashboard Tiles

  Background:
    Given the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona         | Full Name  | Username |
      | Super Persona  | Kristelcfo  | kristel    |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen

  Scenario: Latest Transactions
    When Dashboard Screen is displayed
    And the user scrolls down to 3rd tile(unless it is changed by someone)
    Then Latest Transactions tile is displayed with account name, transaction name, transaction category, amount and running balance per transaction