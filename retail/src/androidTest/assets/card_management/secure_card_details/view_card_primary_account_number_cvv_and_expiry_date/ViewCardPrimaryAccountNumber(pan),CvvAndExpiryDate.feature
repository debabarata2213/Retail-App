Feature: Secure card details
#  This feature is highly environment-dependent.
#  Currently, Entrust services are set up for the following environments:
#  DEV (rnddb) environment requires the Entrust Universal (EU) debug SDK;
#  MB-STG environment requires the Entrust US debug SDK;
#  MB-STABLE environment requires Entrust US production SDK;
#  SEC (rnddb) environment requires Entrust Universal (EU) production SDK.
#  Automated tests can be executed in the MB-STG environment.
#  To test Entrust-powered features in the environments that require Entrust production SDKs (MB-STABLE and SEC (rnddb) environments)
#  - the real device is required for both platforms (iOS and Android), because Entrust Production SDKs won't work on emulator/simulator.

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix           | Default Password |
      | mb-stg       | ref-mb-stg-      | Pass1234         |
      | mb-stable    | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name    | Username  |
      | Super Persona    | Paolo Doe    | paolo     |
    And the user has at least one Active card
    When the user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-paolo" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as cards tile, accounts tile, bottom and header navigation bars etc.

  Scenario: View card primary account number (PAN), CVV and expiry date
    When the user taps on the "Cards" tab in the top navigation bar
    Then the "Card details" screen is opened
    When the user switches to the Active card using the cards carousel
    Then the "View card details" quick actions button is displayed on the "Card details" screen
    When the user taps on the "View card details" quick actions button
    Then a bottom action sheet with "Card number and CVV" and "Card PIN" options is displayed
    When the user taps on the "Card number and CVV" option in the bottom action sheet
    Then the loading screen is displayed
    And after successful loading, the step-up authentication is triggered
    And the "Authorization" screen is opened
    When the user authorizes viewing the Card number and CVV using passcode or biometrics on the "Authorization" screen
    Then the "Card number and CVV" screen is opened
    And the "View Card number and CVV" screen contains a card image (as a background), card number, "Copy card number" button, card CVV, card expiration date, and "Close" (cross) button
    When the user taps on the "Copy card number" button
    Then a "Card number copied to the clipboard for 30 seconds" alert/snackbar is displayed
    When the user taps on the "Close" (cross) button on the "View Card number and CVV" screen
    Then the "View Card number and CVV" screen is closed
    And the "Card details" screen is opened
