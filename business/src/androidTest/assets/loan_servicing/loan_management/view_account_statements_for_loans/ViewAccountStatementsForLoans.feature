Feature: Loan Management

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
  Scenario: View account statements for loans
    When the user taps on the "Accounts" button from bottom navigation
    Then the "Accounts List" screen is displayed to the user
    When the user taps on the first loan account from "Accounts List"
    Then the "Transactions List" screen is diplayed to the user
    When the user taps on the "Statements" button from quick action buttons
    Then the "Account Statements" screen is displayed successfully
    And the date, the statement category, statement category icon and the description per statement displayed in the statement list