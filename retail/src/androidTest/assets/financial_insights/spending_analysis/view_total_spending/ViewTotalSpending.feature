Feature: Spending Analysis

  Background: Log in
    Given the app and device are using the English US locale
    And User opens app
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona    | Full Name             | Username |
      | US Persona | Android US Automation | and-us   |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "<Prefix><Username>" into the "Username" field
    And the user enters "<Default Password>" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    When the user taps on the "Insights" from top navigation bar
    Then Insights screen is displayed

  Scenario: View Total Spending
    Given the "Insights" screen is displayed
    And the "Total" spending is displayed
    When the user taps on previous month
    Then the "Total" spending for the previous month is displayed
    When the user taps on Next month
    Then the "Total" spending for the next month is displayed
