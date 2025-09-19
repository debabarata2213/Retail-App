Feature: Transactions List & Details

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona                          | Full Name               | Username        |
      | Super Persona                    | Kristelcfo              | kristel      |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as accounts tile, latest transactions tile, bottom and header navigation bars etc.

  Scenario: Display Running Balance
    Given the user is on the Dashboard screen
    When the user taps on the "Accounts" button in the bottom navigation bar
    And the user taps on the first "current account" from the list e.g "Current Account .."
    Then the running balance of the first transaction from the list is displayed
    When the user taps on the first transaction from the list
    Then the "Transaction Details" screen is displayed
    And the running balance on the "Transaction Details" screen matches the retrieved running balance from the first transaction of the transaction list
