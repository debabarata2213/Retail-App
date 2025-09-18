Feature: Manage Payments

  @us @un @mobile-android-manual  @mobile-ios-manual
  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username        | Passcode
      | Kristel Jewel (SEPA)    | ukristel    | 00888
    And payment with Rejected by bank status is available
    """
    Stub the payment with Rejected by bank status by setting non-empty rejection reason and rejection code
    Test case for creating payment which is rejected by bank:
    ../initiate-payment
    /view_rejection_reason_and_rejection_code_on_rejected_payments
    /ViewRejectionReasonAndRejectionCodeOnRejectedPayments.feature
    """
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

  Scenario: Approve or reject a payment order
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Transfers" list screen is displayed
    When User selects payment mentioned in the background
    Then Payment details page will appear
    And Rejection reason banner is displayed
    And Rejection reason banner contains rejection reason message and rejection code
