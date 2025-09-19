Feature: Dashboard Tiles

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix           | Default Password |
      | mb-stg       | ref-mb-stg-      | Pass1234         |
      | mb-stable    | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name     | Username     |
      | Super Persona    | Kristel       | kristel      |
    And the user has at least one Active card
    When the user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user taps the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as cards tile, latest transactions tile, bottom and header navigation bars, etc.

  Scenario: Cards tile
    Given the "Dashboard" screen is opened
    And the user has at least 1 card
    When the user scroll down until the cards tile is displayed on the "Dashboard" screen
    Then the cards tile contains a title ("Cards") and information about the card - card image, card name ("{brand} {type}", e.g., "Mastercard Debit"), the "Ending in XXXX" text
    When the user taps on the cards tile
    Then the "Card details" screen is opened
    And the card displayed in the cards tile is the same as the one displayed on the "Card details" screen
    When the user taps on the "Back" (arrow) button in the top navigation bar
    Then the user is redirected back to the "Dashboard" screen
