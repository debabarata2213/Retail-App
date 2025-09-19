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
    And batch is already approved by the first approver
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

  Scenario: Cancel a batch payment
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    When the user clicks the "Batches" tab
    Then the user is redirected to the "Batches" list
    And search for a batch mentioned in background
    When open the batch from Batches List
    Then Batch details screen is displayed. Overview tab is selected by default
    When scroll down to the bottom of the Batch details screen
    Then “Cancel batch payment” button is displayed as link
    When click on “Cancel batch payment” button
    Then “Cancel batch payment” pop-up is opened with two options: “Not now” and “Cancel”
    When click on “Cancel” option
    Then the batch has been cancelled confirmation screen is displayed
    When Click Done on confirmation screen
    Then Batches list is displayed
    When Open batch which was just cancelled
    Then Batch details screen is displayed.
    And Batch status is Cancelled
