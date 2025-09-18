Feature: Budgets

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
    And the user is redirected to the "Dashboard" screen

  Scenario: Create a budget
    When the user taps on the "Insights" from top navigation bar
    Then Insights screen is displayed
    When the user clicks on "Create a budget"
    Then "Choose a category" screen is displayed
    When the user clicks on a category
    Then "Set an amount" screen is displayed
    And an input field for the monthly budget is focused
    And the dollar sign is shown in front of the input's text
    When the user writes 100.00 after the dollar sign
    And clicks on the "Create budget" button
    Then the success screen is displayed
    When the user clicks on the "Done" button
    Then the user is redirected to the "Insights" screen
    And the new budget is visible