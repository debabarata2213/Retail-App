Feature: Export Transactions

  Background:
    Given the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona         | Full Name  | Username |
      | Super Persona  | Paolo Doe  | paolo    |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-paolo" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen

  Scenario: Export a single transaction in PDF
    When the user taps on the "Accounts" button in the bottom navigation bar
    And the user taps on the first account from the list
    Then the "Account Overview" screen is displayed

    When the user taps on the first transaction in the transaction list
    Then the "Transaction Details" screen is displayed

    When the user taps on the "Export" button from the right top corner
    Then the export document preview is displayed