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

  Scenario: Block/unblock a card temporarily
    When the user taps the "Accounts" button in the bottom navigation bar
    Then the "Accounts list" screen is opened with the accounts list
    When the user taps the "Family" button in the top navigation bar
    Then the "Family (participants list)" screen is opened
    When the user taps on a participant’s tile from the list (e.g., "Lyle Hall")
    Then the participant's "Dashboard" screen is opened
    And contains tiles such as latest transactions, accounts, etc.
    And the participant’s name is displayed as the screen title in the top navigation bar
    When the user scrolls down until the cards tile is displayed on the "Dashboard" screen
    Then the cards tile is displayed
    And it contains the title "Cards", the participant’s card image, the card name in the format "{brand} {type}" (e.g., "Mastercard Debit"), and the text "Ending in XXXX"
    When the user taps on the cards tile
    Then the "Card details" screen is opened
    When the user switches to the Active card using the cards carousel
    Then the "Lock card" option is displayed on the "Card details" screen
    And it contains a lock icon
    And the description text "All card transactions will be blocked"
    And a toggle button
    When the user taps the toggle button (changing its state to "on") in the "Lock card" option on the "Card details" screen
    Then a loading overlay is displayed
    When the loading is finished
    Then a dismissible alert with the title "Card is missing or damaged?" appears on the "Card details" screen
    And it contains a "Close" (cross) button
    And the message "If you need a replacement, please order a new card below"
    And the card has a Locked status
    When the user taps the "Back" (arrow) button in the top navigation bar
    Then the user is redirected back to the "Dashboard" screen
    When the user scrolls down until the cards tile is displayed
    Then the cards tile is displayed with a badge showing the Locked status
    When the user taps on the cards tile
    Then the "Card details" screen is opened
    When the user taps the toggle button (changing its state to "off") in the "Lock card" option
    Then a loading overlay is displayed
    When the loading is finished
    Then the dismissible alert with the title "Card is missing or damaged?" disappears from the "Card details" screen
    And the card is no longer has the Locked status
    When the user taps the "Back" (arrow) button in the top navigation bar
    Then the user is redirected back to the "Dashboard" screen
    When the user scrolls down until the cards tile is displayed
    Then the cards tile is displayed without the status badge