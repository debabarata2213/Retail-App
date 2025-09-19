Feature: Manage Batch Payments

  @mobile-android-automation @mobile-ios-automation @us @un
  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username        | Passcode
      | Kristel Jewel (SEPA)    | ukristel    | 00888
    And batch with Entered status is already added with unique name
    # in automated execution, batch is added via API
    # in manual execution, batch is added via web app (no batch creation feature in mobile app)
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

  Scenario: Approve batch (with TS)
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    When the user clicks the "Batches" tab
    Then the user is redirected to the "Batches" list
    When Search for batch which can be approved (Entered) with valid phrase
    Then At least one batch is displayed in results
    When Open first batch from result list
    Then Batch details screen is displayed. Overview tab is selected. Buttons Approve and Reject are visible and enabled
    When Click Approve
    Then Comment screen is displayed
    When Approve Batch without comment
    Then Passcode screen is displayed (TS)
    When correct passcode is provided
    Then Batch has been approved and confirmation screen is displayed
    When Click Done on confirmation screen
    Then Batches list is displayed

  Scenario: Reject batch with a comment (with TS)
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    When the user clicks the "Batches" tab
    Then the user is redirected to the "Batches" list
    When Search for batch which can be approved (Entered) with valid phrase
    Then At least one batch is displayed in results
    When Open first batch from result list
    Then Batch details screen is displayed. Overview tab is selected. Buttons Approve and Reject are visible and enabled
    When Click Reject
    Then Comment screen is displayed
    When Reject Batch with non-empty comment
    Then Passcode screen is displayed (TS)
    When user provides valid Passcode
    Then Batch has been rejected and confirmation screen is displayed
    When Click Done on confirmation screen
    Then Batches list is displayed
    When Open batch details again
    Then Batch has status Rejected
