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

  Scenario: View details of a specific card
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
    And contains the title "Cards", the participant’s card image, the card name in the format "{brand} {type}" (e.g., "Mastercard Debit"), the text "Ending in XXXX"
    When the user taps on the cards tile
    Then the "Card details" screen is opened
    When the user switches to the Active card using the cards carousel
    Then the card in the card carousel contains card image, masked card number, cardholder name, card type, and expiration date
    And all available options to manage the card (such as "Lock card", "Replace card" (for Physical), "Change PIN" (for Debit), "Request PIN" (for Credit), "Spending limits", "Travel notice", "Cancel card") are present under the card carousel on the "Card details" screen
