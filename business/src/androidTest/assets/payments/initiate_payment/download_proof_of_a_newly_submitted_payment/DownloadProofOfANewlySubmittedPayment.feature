Feature: Initiate Payment

  @mobile-android-manual  @mobile-ios-manual
  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Flavour         | Full Name               | Username        | Passcode
      | Universal (UN)  | Kristel Jewel (SEPA)    | ukristel    | 00888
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

  Scenario: Download proof of a newly submitted payment
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Transfers" list screen is displayed
    And There is a floating "New transfer" button appears in the bottom of the screen
    When user clicks "New transfer" button
    Then "Choose transfer type" dialog is displayed
    And Dialog has options "Create payment" and "Foreign Wire"
    When user chooses "Create payment" option
    Then user is navigated to the "From account" list
    And From Account list has search field and list of accounts
    When user chooses first Account with EUR currency
    Then user is navigated to "To Account" list
    And To Account list has search field and list of accounts
    And To account list has "Contacts" and "Own accounts" tabs
    When user chooses "Own accounts" tab
    Then user is navigated to the "To account" list
    When user chooses first Account with EUR currency
    Then user is navigated to the "Transfer details" screen
    And From account, To account, Amount field and transfer description are displayed
    And From account and To account match the selected accounts
    When user enters amount which allows to create payment with max 1 approval required
    And clicks "Continue" button
    Then "Transfer options" screen with SEPA payment type option is displayed
    And SEPA (Standard) option is selected by default
    And Continue button is displayed
    When user clicks "Continue" button
    Then Review transfer screen is displayed
    And From account, To account, Transfer Amount section and Submit button are displayed
    When user clicks "Submit" button
    Then System alert is displayed with "Submit" and "Submit & Approve" buttons
    When user clicks "Submit & Approve" button
    Then Authorize screen is displayed with passcode/faceId option
    When user authorize transfer (with passcode or faceId)
    Then "Transfer Submitted" screen is displayed
    And "Transfer Submitted" screen has "Done", "New transfer" and "Download PDF" buttons
    When user clicks "Download PDF" button
    Then Proof of payment screen is shown with "Share" button
    And Proof of payment contains accounts details, amount, date as selected during payment creation
    When user clicks "Share" button
    Then Native mobile sharing options are displayed
    When user dismiss "Share" dialog
    Then "Share" dialog is closed
    When user clicks "Done" button on proof of payment screen
    Then user is navigated to the "Transfers" list screen