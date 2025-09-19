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

  Scenario: Order Card for a kid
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
    When the user taps on the "+ New card" button on the "Card details" screen
    Then the "Get a new card" screen is opened
    And contains a "Back" (arrow) button in the top navigation bar
    And contains only one card product (junior card - "Backbase Under 18s") in the card carousel
    And the card product contains a card image, product name, product description, and delivery fee
    And contains a "Get card" button
    When the user taps on "Get card" button
    Then the "Delivery details" screen is opened
    And contains the "Delivery address" section with the user address
    And contains the "Delivery time" section with the estimated delivery time
    And contains the "Delivery fee" section with the estimated delivery fee amount
    And contains the "Order new card" button
    When the user taps on the "Order new card" button
    Then the Step-up authentication is triggered
    And the "Authorization" screen is opened
    When the user authorizes ordering new card using passcode or biometrics on the "Authorization" screen
    Then the success screen is opened
    And contains the "New card is on its way" title
    And contains the "You should get it in 3 to 5 business days" message
    And contains the "Done" button
    And contains the "Close" (cross) button (Android only)
    When the user taps on the "Done" button
    Then the "Card details" screen is opened for the new card
    And the new junior card has the first position in the cards carousel
    And the new junior card is Inactive
