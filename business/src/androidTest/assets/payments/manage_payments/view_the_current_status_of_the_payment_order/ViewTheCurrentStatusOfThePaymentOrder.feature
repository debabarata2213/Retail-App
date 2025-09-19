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

  Scenario: View the current status of the payment order
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Transfers" list screen is displayed
    And The payment status appears for each item in transfers list
    When user opens the payment to view transfer details
    Then payment status should appear in summary stack view
