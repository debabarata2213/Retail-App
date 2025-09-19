Feature: Account Overview & Details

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

  Scenario: Display The Account Status
    Given the user is on the Dashboard screen
    When the user taps on the "Accounts" tab in the bottom navigation bar
    Then the user should be navigated to the "My Accounts" screen

    When the user checks if there are any closed accounts in the list
    Then the user taps on the first closed account from the list
    And the user should be navigated to the "Transaction List" screen

    When the user checks if the account details screen contains the status "Closed" for the account
    Then the account name should be displayed as "accountName" in the account details screen
    And the account status should be displayed as "Closed"

    When the user goes back to the "My Accounts" screen
    Then the user should be able to see the "Current Accounts" section title displayed

    When the user checks if there are any inactive accounts in the list
    Then the user taps on the first inactive account from the list
    And the user should be navigated to the "Transaction List" screen

    When the user checks if the account details screen contains the status "Inactive" for the account
    Then the account name should be displayed as "accountName" in the account details screen
    And the account status should be displayed as "Inactive"