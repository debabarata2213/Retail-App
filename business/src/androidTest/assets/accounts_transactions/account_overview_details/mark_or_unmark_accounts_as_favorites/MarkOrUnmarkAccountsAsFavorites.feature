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

  Scenario: Mark Or Unmark Accounts As Favorites
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then the "Accounts" screen is displayed

    When the "Show All" button is displayed in the Accounts Screen
    Then the user taps on the "Show All" button
    And the "Favorite Accounts" list is displayed and fully loaded
    When the user selects the first account from the favorites list
    And the user taps on the "Favorite" icon in the account overview screen
    When the user taps the back button
    Then the user navigates to the "Favorite Accounts" list
    And the unfavorited account is removed from the favorites list
    When the user navigates back to the "Accounts" screen
    And the user taps on the first account from the accounts list for example "Android US Current Account"
    And the user taps on the "Favorite" icon in the account overview screen
    And the user navigates back to the "Accounts" screen
    And the user taps on the "Show All" button again
    Then the "Favorite Accounts" list is displayed
    And the Favorite Account List includes favorite account that we just assigned(example "Android US Current Account") as favorite
    And masked account number, balance, account name are displayed for that account as well

    When the "Show All" button is not displayed in the Accounts Screen
    And the user taps on the the first account from the list
    And the user taps on the "Favorite" icon to mark it as favorite
    And the user taps on the back button
    Then the "Show All" button is displayed in the Accounts Screen
    When the user taps on "Show All" button
    Then the "Favorite Accounts" list is displayed and fully loaded
    And favorited account should be displayed in the "Favorite Accounts" list
    Then the user taps on the favorited account
    And the user taps on the "Favorite" icon to mark it as unfavorite
    And the user taps on back button
    Then the user returns to the "Favorite Accounts" list again
    Then the "Favorites Accounts" list screen displayed
    And the unfavorited account should not be in the "Favorite Account" list

