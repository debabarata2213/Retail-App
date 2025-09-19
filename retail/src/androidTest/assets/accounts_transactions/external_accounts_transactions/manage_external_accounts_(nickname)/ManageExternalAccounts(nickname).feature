Feature: External Accounts & Transactions

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona    | Full Name             | Username |
      | US Persona | Android US Automation | and-us   |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stg-and-us" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as accounts tile, latest transactions tile, bottom and header navigation bars etc.
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then "Accounts List" screen is displayed
    And the user checks if an "external account" labeled with "Dag Site" is displayed
    When there is no "external account" in the list
    Then the user clicks on the "Link External Account" button from "Quick Actions" buttons
    And the "Web View" contains financial institution list will be displayed with a search financial institution field on top of the list
    When the user searches for "Dag Site"
    Then search result contains "Dag Site" is displayed to the user
    When the user clicks on the "Dag Site"
    Then the financial institution "Login Screen" will be displayed to the user
    When the user types "BackbaseTest1.site16441.4" as username and "site16441.4" as password and clicks on the "Login" button
    Then the external accounts should be displayed to the user
    When the user "deselects" all the accounts except "Test AF Checking"
    And the user clicks on the continue button
    Then a notification will be displayed asking whether you want to confirm & continue
    When the user taps on confirm & continue button from the notification
    Then the account will be linked
    And the user will be redirected to the "Accounts List" screen
    And an info message will be displayed to the user which contains "You have connected new accounts"
    When the user refreshes the screen couple of times
    Then the linked account should be visible in the Accounts List

  Scenario: Manage external accounts nickname
    When the user on the Accounts List screen
    And the user retrieves the first external account name for example: TEST AF Checking with Dag Site label on top
    And the user taps on the first external account from the list labeled as "Dag Site" for example: TEST AF Checking
    And the user navigates to "Account Details"
    And the user taps on the "Edit Account Name" button
    And the user enters "newAccountName" as the new account name
    And the user taps the "Save" button
    And the user taps the "Got It" button
    Then the account name is displayed as "newAccountName"

    # Revert back to the previous account name
    When the user taps on the "Edit Account Name" button
    And the user enters the original account name for example: TEST AF Checking
    And the user taps the "Save" button
    And the user taps the "Got It" button
    Then the account name is displayed as the initial account name for example: TEST AF Checking
