Feature: Lock or unlock cards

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
    When the user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as cards tile, latest transactions tile, bottom and header navigation bars etc.

  Scenario: Temporarily block/unblock debit/credit card
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then the "Accounts" screen is opened
    When the user taps on the "Cards" tab in the top navigation bar
    Then the "Card details" screen is opened
    When the user switches to the Active card using cards carousel
    Then the "Lock card" option is displayed on the "Card details" screen
    And contains a lock icon and the "All card transactions will be blocked" description text
    And contains a toggle button
    When the user taps on the toggle button (changing its state to "on") in the "Lock card" option on the "Card details" screen
    Then the loading overlay is displayed
    When the loading is finished
    Then the dismissable alert with "Card is missing or damaged?" title appears on the "Card details" screen
    And contains a "Close" (cross) button
    And contains the "If you need a replacement, please order a new card below" message
    And the card is Locked
    When the user taps on the toggle button (changing its state to "off") in the "Lock card" option on the "Card details" screen
    Then the loading overlay is displayed
    When the loading is finished
    Then the dismissable alert with "Card is missing or damaged?" title disappears on the "Card details" screen
    And the card is not Locked