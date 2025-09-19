Feature: Change PIN

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix           | Default Password |
      | mb-stg       | ref-mb-stg-      | Pass1234         |
      | mb-stable    | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name     | Username     |
      | Super Persona    | Kristelcfo    | kristel   |
    And the user has at least one Active Debit card
    When the user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user taps the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as cards tile, latest transactions tile, bottom and header navigation bars, etc.

  Scenario: Change PIN code for debit/credit cards
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then the "Accounts" screen is opened
    When the user taps on the "Cards" tab in the top navigation bar
    Then the "Card details" screen is opened
    When the user switches to the Active Debit card using the cards carousel
    And the user taps on the "Change PIN" option
    Then the "Change PIN" screen is opened
    And numeric keyboard is displayed
    And contains the card back image
    And contains the "Back" (arrow) button
    And contains the subtitle with the "Continue by entering your CVV code" text
    And contains the "You’ll find it on the back of your card" message
    And contains an input field for the CVV code
    When the user enters the CVV code of the card
    Then the "Choose new PIN" screen is opened
    And numeric keyboard is displayed
    And contains the card back image
    And contains the "Back" (arrow) button
    And contains the subtitle with the "Choose your new PIN" text
    And contains the "You’ll have to confirm it in the next step" message
    And contains an input field for the PIN code
    When the user enters a new PIN code for the card
    Then the "Confirm PIN" screen is opened
    And numeric keyboard is displayed
    And contains the card back image
    And contains the "Back" (arrow) button
    And contains the subtitle with the "Confirm your new PIN" text
    And contains an input field for the PIN code
    And contains the "Confirm new PIN" button
    When the user enters the same PIN code for the card
    And taps on the "Confirm new PIN" button
    Then the success screen is opened
    And contains the "PIN changed" title
    And contains the "It will be in effect right away" message
    And contains the "Done" button
    And contains the "Close" (cross) button (Android only)
    When the user taps on the "Done" button
    Then the "Card details" screen is opened