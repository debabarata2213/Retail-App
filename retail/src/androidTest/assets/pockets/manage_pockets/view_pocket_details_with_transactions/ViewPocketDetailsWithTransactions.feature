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
    When the user taps on the "Accounts" button in the bottom navigation bar
    And the user taps on the "Pockets" from top navigation bar
    Then the "Tutorial Screen" is displayed with continue button
    When the user taps on the continue button
    Then the Pockets List screen is displayed with Create Pocket or Add pocket button (depends on existing pocket)
    When the user taps on the Create Pocket or Add pocket button depends on availability
    Then Create Pocket screen is displayed with Image Selector and Pocket name input and continue button
    When the user taps on the continue button with default pocket name(Home)
    Then the Goal Screen is displayed with goal amount field, goal date field and continue button
    When the user enters and amount for example "1"
    And the user taps on the continue button
    Then the Review Pocket screen is displayed
    When the user taps on the Confirm Pocket button
    Then the Success screen is displayed
    When the user taps on the View Pocket button
    Then the Pocket Details screen should be displayed

  Scenario: View Pocket Details with Transactions
    When the user taps on the Add Money button
    Then the Add Money screen is displayed
    When the user selects the first account(does not matter) from "From" field
    And the user enters an amount to the Amount field
    And the user clicks the Continue button
    Then the Review Trasnfer screen is displayed
    When the user taps on the "Confirm and transfer" button
    Then the "Success" screen should be displayed
    When the user taps on the "View Pocket" button

    Then the user is navigated to the "Pocket Details" screen
    And the "Transaction List" should be displayed with transaction icon, tranaction name, transaction amount, transaction subtitle, add money and withdraw button

    When the user taps on the more(3 dots) button from Pocket Details screen
    And the user taps on the Delete Pocket button from Bottom Sheet
    Then notification with Withdraw button should be displayed
    When the user taps on the Withdraw button
    And the user selects an account from "To" list
    And the user enters full amount in the pocket which is displayed under the Amount field
    And the user taps on the Continue button
    Then "Review" transfer screen should be displayed
    When the user taps on the Confirm and Transfer button from Review Screen
    Then the "Success Screen" should be displayed
    When the user taps on the View Pocket button from Success Screen
    Then the user navigated to the Pocket Details screen

    When the user taps on the more(3 dots) button from Pocket Details screen
    And the user taps on the Delete Pocket button from Bottom Sheet
    Then notification with Delete button should be displayed
    When the user taps on the Delete button from notification
    Then the pocket should be deleted and the user should be navigated to the Pockets List screen
    And the pocket that the user has deleted should not be in the list anymore