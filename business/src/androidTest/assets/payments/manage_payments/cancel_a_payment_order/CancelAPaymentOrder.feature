Feature: Manage Payments

  @mobile-android-automation @mobile-ios-automation @us @un
  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username        | Passcode
      | Kristel Jewel (SEPA)    | ukristel    | 00888
    And payment with Entered status is already added
    # new payment can be created with mobile app
    # in automation, payment is created before test execution
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ukristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log in" button
    Then Create passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then Confirm passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" page

  Scenario: Cancel a payment order
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Transfers" list screen is displayed
    When user taps any transfer which can be cancelled (e.g. Approved, Entered)
    Then Transfer details screen is displayed
    And Cancel transfer button is displayed on the bottom
    When User clicks cancel transfer button
    Then Confirmation dialog is displayed with Not Now and Cancel buttons
    When User clicks Not now (decline) button
    Then Alert is closed
    And Transfer details screen is displayed again
    When User clicks cancel transfer button
    Then Confirmation dialog is displayed
    When User clicks confirm button
    Then Confirmation screen is displayed with transfer cancelled title
    When User clicks done on confirmation screen
    Then Transfer list is displayed
    And Transfer is marked as Cancelled
