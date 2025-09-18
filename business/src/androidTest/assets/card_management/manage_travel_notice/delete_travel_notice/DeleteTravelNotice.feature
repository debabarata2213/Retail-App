Feature: Manage travel notice

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix           | Default Password |
      | mb-stg       | ref-mb-stg-      | Pass1234         |
      | mb-stable    | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name     | Username     |
      | Super Persona    | Kristelcfo    | kristel   |
    And the user has at least one Active card
    And the user has at least one travel notice
    When the user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as cards tile, latest transactions tile, bottom and header navigation bars etc.

  Scenario: Delete travel notice
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then the "Accounts" screen is opened
    When the user taps on the "Cards" tab in the top navigation bar
    Then the "Card details" screen is opened
    When the user switches to the Active card using cards carousel
    Then the "Travel notice" option is displayed on the "Card details" screen
    And contains a plane icon and the "Prevent fraud alerts during your travels by setting a travel notice" description text
    When the user taps on the "Travel notice" option on the "Card details" screen
    Then the "Travel notice" screen is opened
    And contains a travel notice list
    And contains the "Back" (arrow) button in the top navigation bar
    And contains the "+" button in the top navigation bar
    And each travel notice in the travel notice list contains a plane icon, the departure and return dates (e.g. "Apr 19, 2025 - Apr 20, 2025"), a bin (delete) icon, destinations (e.g. "Afghanistan, Alabama (USA)"), a phone number (e.g. "0987654321")
    When the user taps on the bin (delete) icon for the first travel notice in the travel notice list
    Then the "Delete travel notice?" dialog is opened
    And contains the "Keep it" button
    And contains the "Delete" button
    And contains a message with the "This travel notice will be permanently deleted" text
    When the user taps on the "Delete" button
    Then the snackbar/alert with the "Travel notice deleted" text appears
    And the first travel notice is removed from the travel notice list