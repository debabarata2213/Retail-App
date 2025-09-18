Feature: Cards

  Background:
    Given the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona         | Full Name  | Username |
      | Super Persona   | Amy Hall   | amy      |
    And the family banking participant ("Lyle Hall") has at least one Active card
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-amy" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen

  Scenario: Change PIN code for debit/credit cards
    When the user taps the "Accounts" button in the bottom navigation bar
    Then the "Accounts list" screen is opened with the accounts list
    When the user taps the "Family" button in the top navigation bar
    Then the "Family (participants list)" screen is opened
    When the user taps on participant’s tile from the list (e.g., "Lyle Hall")
    Then the participant's "Dashboard" screen is opened
    And contains tiles like latest transactions, accounts, etc.
    And the name of the participant is displayed as the screen title in the top navigation bar
    When the user scrolls down until the cards tile is displayed on the "Dashboard" screen
    Then the cards tile is displayed
    When the user taps on the cards tile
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
    When the user enters the CVV code of the card (e.g., "123")
    Then the "Choose new PIN" screen is opened
    And numeric keyboard is displayed
    And contains the card back image
    And contains the "Back" (arrow) button
    And contains the subtitle with the "Choose your new PIN" text
    And contains the "You’ll have to confirm it in the next step" message
    And contains an input field for the PIN code
    When the user enters a new PIN code for the card (e.g., "1234")
    Then the "Confirm PIN" screen is opened
    And numeric keyboard is displayed
    And contains the card back image
    And contains the "Back" (arrow) button
    And contains the subtitle with the "Confirm your new PIN" text
    And contains an input field for the PIN code
    And contains the "Confirm new PIN" button
    When the user enters the same PIN code for the card (e.g., "1234")
    And taps on the "Confirm new PIN" button
    Then the success screen is opened
    And contains the "PIN changed" title
    And contains the "It will be in effect right away" message
    And contains the "Done" button
    And contains the "Close" (cross) button (Android only)
    When the user taps on the "Done" button
    Then the "Card details" screen is opened