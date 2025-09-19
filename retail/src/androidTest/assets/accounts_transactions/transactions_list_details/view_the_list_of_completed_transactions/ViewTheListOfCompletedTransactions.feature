Feature: Transactions List & Details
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

  Scenario: View the list of completed transactions
    When the user taps on the "Accounts" button in the bottom navigation bar
    And the user taps on the first account from the list
    And the user redirect to the "Transaction List" screen
    Then the user should see the completed transactions title
    And the user should see a list of completed transactions
    When the user scrolls to the end last transaction
    Then the "Search older transactions" call to action is shown
