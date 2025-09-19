Feature: Add card to wallet (Add-On)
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

  Scenario: Add card to Google Pay
    When the user taps on the "Cards" tab in the top navigation bar
    Then the "Card details" screen is opened
    When the user switches to the Active card using the cards carousel
    Then a "Add to Google Pay" button is displayed on the "Card details" screen
    When the user taps on the "Add to Google Pay" button
    Then the native add to Google Pay flow is started
    When the user completes the flow of adding card to Google Pay
    Then the success screen is opened
    And contains the "Card added to Google Pay" title
    And contains the "Pay with your card using Google Pay in shops, in apps or online. Use Google Pay wherever you see these symbols." message
    And contains an image of contactless card
    And contains an image of the Google Pay logo
    And contains the "Close" (cross) button
    And contains the "Done" button
    When the user taps on the "Done" button
    Then the "Card details" screen is opened
    And the "Added to Google Pay" text is displayed
