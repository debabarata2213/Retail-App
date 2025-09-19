Feature: Account Overview & Details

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

  Scenario: Set modify account alias nickname
    When the user taps on the "Accounts" button in the bottom navigation bar
    And the user retrieves the first account name for example Current Account US
    And the user taps on the first account from the list
    And the user navigates to "Account Details"
    And the user taps on the "Edit Account Name" button
    And the user enters "newAccountName" as the new account name
    And the user taps the "Save" button
    And the user taps the "Got It" button
    Then the account name is displayed as "newAccountName"

    When the user taps on the "Edit Account Name" button
    And the user enters the original account name (the first account name retrieved in the beginning)
    And the user taps the "Save" button
    And the user taps the "Got It" button
    And the account name is displayed as how it was before for example Current Account US

