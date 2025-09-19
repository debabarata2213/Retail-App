Feature: Manage Batch Payments

  @us @un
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

  Scenario: Approve batch
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    When the user clicks the "Batches" tab
    Then the user is redirected to the "Batches" list
    When the user clicks search bar
    Then batches "Search" Screen is displayed
    When the user type unique name of batch in search bar
    Then exactly one batch is displayed in the results
    When the user clicks the batch from the result list
    Then the "Batch Details" screen is displayed
    And the "Overview" tab is selected
    And the "Approve" and "Reject" buttons are visible and enabled
    When the user clicks the "Approve" button
    Then the "Approve batch" screen with comment field is displayed
    When the user clicks "Approve" button (with empty comment field)
    Then the batch has been approved
    And the batch approval "Confirmation" screen with "Batch approved" title is displayed
    When the user clicks the "Done" button on the "Confirmation" screen
    Then the "Batches" list screen is displayed

  @mobile-android-manual @mobile-ios-manual @us @un
  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username        | Passcode
      | Kristel Jewel (SEPA)    | ukristel    | 00888
    And batch with Entered status is already added with unique name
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
  Scenario: Reject batch with a comment
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    When the user clicks the "Batches" tab
    Then the user is redirected to the "Batches" list
    When the user clicks search bar
    Then batches "Search" Screen is displayed
    When the user type unique name of batch in search bar
    Then exactly one batch is displayed in the results
    When the user clicks the batch from the result list
    Then the "Batch Details" screen is displayed
    And the "Overview" tab is selected
    And the "Approve" and "Reject" buttons are visible and enabled
    When the user clicks the "Reject" button
    Then the "Reject batch" screen with comment field is displayed
    When the user types "Incorrect Beneficiary" in comment field
    And clicks "Reject" button
    Then the batch has been rejected
    And the batch rejection "Confirmation" screen with "Batch rejected" title is displayed
    When the user clicks the "Done" button on the "Confirmation" screen
    Then the "Batches" list screen is displayed
