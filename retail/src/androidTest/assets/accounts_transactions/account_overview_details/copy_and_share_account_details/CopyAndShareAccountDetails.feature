Feature: Account Overview & Details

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

  Scenario: Copy and share account details
    When the user taps on the "Accounts" button in the bottom navigation bar
    And the user taps on the first "current account" from the list e.g "Current Account .."
    Then the "Account Overview" screen is displayed

    When the user taps on the "Details" button from the Quick Action Buttons
    Then the "Account Details" screen is displayed

    When if the copy button is displayed on the Account Details screen
    Then the user taps on the "Copy" button displayed next to the Account Number
    And the account number is copied to the clipboard
    When the user taps on the "Unmask" button displayed next to the Account Number
    Then the full account number is displayed
    And the displayed account number matches the copied account number