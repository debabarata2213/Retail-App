Feature: Order new card

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix           | Default Password |
      | mb-stg       | ref-mb-stg-      | Pass1234         |
      | mb-stable    | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name     | Username     |
      | Super Persona    | Kristelcfo    | kristel   |
    When user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as cards tile, latest transactions tile, bottom and header navigation bars etc.

  Scenario: Order a new physical card
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then the "Accounts" screen is opened
    When the user taps on the "Cards" tab in the top navigation bar
    Then the "Card details" screen is opened
    When the user taps on the "+ New card" button on the "Card details" screen
    Then the "Get a new card" screen is opened
    And contains a "Back" (arrow) button in the top navigation bar
    And contains a carousel with card products
    And each card product contains a card image, product name, product description, and delivery fee
    And contains a "Get card" button
    When the user selects the physical card product ("Backbase Standard") in the card carousel
    And the user taps on "Get card" button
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
    And the new physical card has the first position in the cards carousel
    And the new physical card is Inactive