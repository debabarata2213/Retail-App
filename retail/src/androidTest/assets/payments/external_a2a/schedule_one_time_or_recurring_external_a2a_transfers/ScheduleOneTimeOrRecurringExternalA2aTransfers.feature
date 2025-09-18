Feature: External A2A

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona         | Full Name          | Username |
      | Super Persona   | Android US Automation  | and-us    |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stg-and-us" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as accounts tile, latest transactions tile, bottom and header navigation bars etc.

  Scenario: Schedule one-time or recurring external A2A transfers
    When the user taps on the "Move Money" button in the bottom navigation bar
    Then the "Move Money" screen is displayed to the user with transfer options
    When the user taps on the "Make a transfer" button from the transfer options
    Then the "Make Transfer" modal is displayed to the user
    When the user taps on the "From" field
    And the user taps on "External accounts" list
    And the user selects the first account from the External Accounts list
    And the user taps on the "To" field
    And the user selects the first account from the Internal Accounts listt
    And the user enters the random text to the Description field
    When the user selects the "Recurring" for the "When" input field
    And the user enters "123" to the amount field
    And the user taps on the "Continue and review" button
    Then the "Review" screen should be displayed to the user
    When the user taps on the "Confirm and schedule" button
    Then the "Success" screen contains "Transfer scheduled" text should be displayed
