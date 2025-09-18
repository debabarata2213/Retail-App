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

  Scenario: Show hide accounts
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then the "Accounts" screen is displayed

    When the user taps on the "Edit Accounts" button from the quick action buttons
    Then the "Edit Accounts" screen is displayed

    When the user taps to hide or unhide the first account for example "Android US Current Account"
    And the user navigates to the "Accounts" screen
    Then the number of accounts should change
    And the account visibility is updated(for example if it was shown before then it should be hidden)

    When the user taps on the "Edit Accounts" button again
    And the user hides or unhides the first account again
    Then the account visibility is updated to the initial state again
