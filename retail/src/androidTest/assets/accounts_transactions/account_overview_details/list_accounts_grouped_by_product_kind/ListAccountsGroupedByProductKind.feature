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

  Scenario: List accounts grouped by product kind
    When the user taps on the "Accounts" tab in the bottom navigation bar
    Then the user should be navigated to the "My Accounts" screen
    And the "Current Accounts" section title is displayed
    And the "Saving Accounts" section title is displayed
    And the "Loan Accounts" section title is displayed
    And the "Investments" section title is displayed
