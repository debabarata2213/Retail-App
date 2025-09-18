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

  Scenario: View list of all favorite accounts
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then the "Accounts" screen is displayed

    When "Show All" button for favorite accounts is displayed
    And the user taps on the "Show All" button
    Then the "Favorite Accounts" list is displayed completely
    And masked account number, balance and account name are displayed per favorite account in the list

    When the "Show All" button for favorite accounts is not displayed
    And the user taps on the first account from the list
    Then the "Account Overview" screen is displayed
    When the user taps on the "Favorite(star)" icon
    And the user navigates back to the "Accounts" screen
    And the user taps on the "Show All" button for favorite accounts
    Then the "Favorite Accounts" list is displayed completely
    And the list includes only one favorite account that we just assigned as favorite
    And masked account number, balance, account name and end of list message are displayed for the account that we just assigned as favorite
    When the user taps the first favorite account
    Then the "Account Overview" screen is displayed
    And the user taps on the "Favorite(star)" icon to update the status back to initial state

