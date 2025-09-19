Feature: Activate new card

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

  Scenario: Activate the physical card delivered via the app
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then the "Accounts" screen is opened
    When the user taps on the "Cards" tab in the top navigation bar
    Then the "Card details" screen is opened
    When the user switches to the Active card using the cards carousel
    Then the alert with "Activation pending" title is displayed on the "Card details" screen
    And contains the "You need to activate this card before you can use it" message
    And contains the "Activate now" button
    When the user taps on the "Activate now" button
    Then the "Activate card" screen is opened
    And numeric keyboard is displayed
    And contains the card back image
    And contains the subtitle with the "Enter your CVV code" text
    And contains the "You’ll find it on the back of your card" message
    And contains an input field for the CVV code
    And contains the "Activate card" button
    When the user enters the CVV code of the card
    And taps on the "Activate card" button
    Then the step-up authentication is triggered
    And the "Authorization" screen is opened
    When the user authorizes activating the card using passcode or biometrics on the "Authorization" screen
    Then the success screen is opened
    And contains the "Your card is now active" title
    And contains the "You can start using it right away" message
    And contains the "Done" button
    When the user taps on the "Done" button
    Then the "Card details" screen is opened for the recently activated card
    And the card is Active