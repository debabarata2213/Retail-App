Feature: Search & Filter Transactions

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

  Scenario: Transaction search
    When the user taps on the "Accounts" button in the bottom navigation bar
    And the user taps on the first account from the list
    Then the "Account Overview" screen is displayed

    When the user taps on the "Search" icon in the Account Overview screen
    Then the "Transaction Search" screen is displayed

    When the user enters the first transaction title into the search field
    Then the corresponding search result is displayed

    When the user taps the "Apply" button
    Then the search result is successfully applied

    When the user checks the transaction details
    Then the transaction by name and amount is correctly displayed in the results

