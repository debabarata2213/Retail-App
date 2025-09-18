Feature: Manage Pockets

  Background:
    Given the available environments are:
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

  Scenario: View the list of pockets
    When the user taps on the "Accounts" button in the bottom navigation bar
    And the user taps on the "Pockets" from top navigation bar
    Then the "Tutorial Screen" is displayed with continue button
    When the user taps on the continue button
    Then the Pockets List screen is displayed with Create Pocket or Add pocket button (depends on existing pocket)
    When the user taps on the Create Pocket or Add pocket button depends on availability
    Then Create Pocket screen is displayed with Image Selector and Pocket name input and continue button
    When the user taps on the continue button with pocket name(fox example "Home 5")
    Then the Goal Screen is displayed with goal amount field, goal date field and continue button
    When the user enters and amount for example 1
    And the user taps on the continue button
    Then the Review Pocket screen is displayed
    When the user taps on the Confirm Pocket button
    Then the Success screen is displayed
    When the user taps on the View Pocket button
    Then the Pocket Details screen should be displayed
    When the user taps on the back button
    Then the user is navigated to the Pockets List screen
    And the pocket created with the name that we have choosen should be displayed in the list