Feature: Dashboard Tiles

  Background:
    Given the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona         | Full Name  | Username |
      | Super Persona  | Paolo Doe  | paolo    |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-paolo" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen

  Scenario: Account And Balance Aggregations
    When Dashboard Screen is displayed
    Then Total Balance tile is displayed with total balance amount and the number of the accouns
    When the user taps on the Total Balance
    Then the Total Balance detail which contains balance per account type group is displayed
    When the user navigates back to Dashboard Screen
    Then Dashboard Screen is displayed
    And Account Tile with account name, account number and account balance per account are displayed
    When the user taps on the first account from the Account Tile
    Then Account Overview is displayed with transaction list, quick actions buttons such as transfer/details/moore button which contains export and statements, account name and balance info