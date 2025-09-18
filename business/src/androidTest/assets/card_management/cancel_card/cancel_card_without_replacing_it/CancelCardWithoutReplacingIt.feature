Feature: Cancel card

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

  Scenario: Cancel card without replacing it
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then the "Accounts" screen is opened
    When the user taps on the "Cards" tab in the top navigation bar
    Then the "Card details" screen is opened
    When the user switches to the Active card using cards carousel
    Then the "Cancel card" option is displayed on the "Card details" screen
    And contains a bin icon and the "Permanently terminate your card" description text
    When User taps on the "Cancel card" option
    Then the modal with the "Cancel *card_brand* *card_type* card ending in XXXX?" title is displayed
    And it contains the "Keep it" and "Cancel card" buttons
    And it contains the subtitle with the "This action is irreversible. You can also lock the card instead if you just need to temporarily disable it." message
    When User taps on the "Cancel card" button
    Then the loading overlay is displayed
    When the loading is finished
    Then the snackbar/alert with the "Your card is cancelled" text appears
    And the "Card details" screen is reloaded with the first card preselected in the cards carousel
    And the cancelled card is removed from the cards carousel
