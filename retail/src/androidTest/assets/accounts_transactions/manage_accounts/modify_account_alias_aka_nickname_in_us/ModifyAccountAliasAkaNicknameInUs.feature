Feature: Manage Accounts
  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona                          | Full Name               | Username        |
      | Super Persona                    | Paolo Doe              | paolo     |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-paolo" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as accounts tile, latest transactions tile, bottom and header navigation bars etc.

  Scenario: Modify account alias aka Nickname in US
    Given the user is on the Dashboard screen
    When the user taps on the "Accounts" button in the bottom navigation bar
    And the user retrieves the current account name for example: Current Account
    And the user taps on the first account from the list
    And the user navigates to "Account Details"
    And the user taps on the "Edit Account Name" button
    And the user enters "newAccountName" as the new account name
    And the user taps the "Save" button
    And the user taps the "Got It" button
    Then the account name is displayed as "newAccountName"

    # Revert back to the previous account name
    When the user taps on the "Edit Account Name" button
    And the user enters the original account name
    And the user taps the "Save" button
    And the user taps the "Got It" button
    Then the account name is displayed as the initial account name for example: Current Account

