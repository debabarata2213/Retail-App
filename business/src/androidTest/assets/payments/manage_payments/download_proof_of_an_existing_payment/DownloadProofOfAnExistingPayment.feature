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
    And payment with Accepted or Processed status is already added
    # Payment accepted/processed is a payment with all required approvals
    # depending on payment amount it can be 2 approvals or more
    # in automation, payment is created and approved by 2 users before test execution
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

  Scenario: Download proof of an existing payment
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Transfers" list screen is displayed
    When User tap any payment with status Accepted or Processed mentioned in background
    Then the user will be directed to the payment details page of this specific payment.
    And A Download button will appear in the header of the page
    When User clicks on the download button
    Then Payment confirmation pdf will appear
    And The pdf will contain all the payment details
    And there will be a share button in the header of the page
    When User clicks on Share button
    Then The native platform sharing behaviour will triggered
    When User Clicks save to files
    Then the payment confirmation will be downloaded to the device
    And The user can access the pdf loy from his mobile
    When User dismiss the sharing option
    And Clicks the back button
    Then The user will be navigated back to the payment details screen
