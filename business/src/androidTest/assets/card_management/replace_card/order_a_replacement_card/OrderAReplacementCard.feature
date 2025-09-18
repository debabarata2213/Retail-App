Feature: Replace card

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
    And the user taps the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as cards tile, latest transactions tile, bottom and header navigation bars, etc.

  Scenario: Order a replacement card
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then the "Accounts" screen is opened
    When the user taps on the "Cards" tab in the top navigation bar
    Then the "Card details" screen is opened
    When the user switches to the Active card using the cards carousel
    And the user taps on the "Replace card" option
    Then the "Replace card" screen is opened
    And contains the card with card image, masked card number, cardholder name, card type, and expiration date
    And contains options to select the reason for the replacement such as "Damaged card", "Lost card", "Stolen card"
    And contains the "Back" (arrow) button
    When the user selects the "Lost card" reason
    Then the "Delivery details" screen is opened
    And contains an alert with the "Your card will be cancelled" title and the "To protect your security, we'll cancel your current card immediately" message
    And contains a "Delivery address" section with the user address
    And contains a "Delivery time" section with the estimated delivery time
    And contains a "Replacement fee" section with the estimated replacement fee amount
    And contains a "Order new card" button
    When the user taps on the "Order new card" button
    Then the success screen is opened
    And contains the "Your card is on its way" title
    And contains the "You should get your new card in 3 to 5 business days" message
    And contains the "Done" button
    And contains the "Close" (cross) button (Android only)
    When the user taps on the "Done" button
    Then the "Card details" screen is opened
    When the user switches to the recently replaced card using the cards carousel
    Then the card status is Cancelled
