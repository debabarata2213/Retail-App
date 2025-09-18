Feature: Account Overview & Details

  Background:
    Given the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona         | Full Name  | Username |
      | Super Persona   | Amy Hall   | amy      |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-amy" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
  Scenario: View Childs Statement
    When the user taps on the "Accounts" from the bottom navigation
    Then the Accounts List screen is displayed with accounts info per list item such as title, balance, account number etc.
    And the user taps on the Family button from the Header Navigation
    Then the "Participants Accounts List" should be displayed
    When the user taps on the first participant account from the list for example with the Teddy Miller
    Then Child Accounts Dashboard should be displayed with Dashboard Tiles like Latest Transactions, Current Accounts etc.
    And the name of the account should be displayed on the screen for example Teddy Miller
    When the user taps on the first account from the list
    Then Account Overview screen is displayed with transaction list, quick action buttons, account name and balance info
    When the user taps on the Statements button from the quick action buttons
    Then the "Account Statements" list screen is displayed successfully
    And the date, the statement category and the description per statement displayed in the list
    When the user taps on the first statement from the list
    Then the PDF statement and the share button are displayed successfully
