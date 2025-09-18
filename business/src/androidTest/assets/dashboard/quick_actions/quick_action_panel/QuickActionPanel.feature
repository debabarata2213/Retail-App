Feature: Quick actions

  @mobile-android-automation @mobile-ios-automation @us @un
  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Flavour         | Full Name               | Username        | Passcode
      | Universal (UN)  | Kristel Jewel (SEPA)    | ukristel    | 00888
      | USA (US)        | Kristel Jewel           | kristel      | 00888
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ukristel" or "kristel" into the "Username" field (depending on test case flavour)
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then Create passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then Confirm passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" page

  Scenario: [UN] Quick action panel
    Given Dashboard screen is displayed
    And Accounts list is displayed
    And Total balance is displayed
    And Quick action panel with Transfer and Add Contact button is displayed
    When the user clicks transfer button
    Then "Choose transfer type" dialog is displayed
    And Dialog has options "Create payment" and "Foreign Wire"
    When user chooses "Create payment" option
    Then user is navigated to the "From account" list
    And From Account list has search field and list of accounts
    When user chooses Account with EUR currency
    Then user is navigated to "Transfer to" list
    And Transfer to list has search field and list of accounts
    And Transfer to list has "Contacts" and "Own accounts" tabs
    When user stays on Contacts tab
    And user chooses contact from the "Transfer to" list
    Then Contact/Beneficiary details screen are displayed
    When user clicks "Continue" button
    Then user is navigated to the "Transfer details" screen
    And From account, To account, Amount field, When section and transfer description are displayed
    When user enters amount
    And clicks "Continue" button
    Then "Transfer options" screen with SEPA payment type option is displayed
    And Continue button is displayed
    When user clicks "Continue" button
    Then "Review transfer" screen is displayed
    And From account, To account, Transfer Amount section and Submit button are displayed
    When user clicks "Submit" button
    Then System alert is displayed with "Submit" and "Submit & Approve" buttons
    When user clicks "Submit" button
    Then Authorize screen is displayed with passcode/faceId option
    When user authorize transfer (with passcode or faceId)
    Then "Transfer Submitted" screen is displayed
    And "Transfer Submitted" screen has "Done" and "New transfer" buttons
    When user clicks "Done" button
    Then user is navigated to Dashboard screen

  Scenario: [US] Quick action panel
    Given Dashboard screen is displayed
    And Accounts list is displayed
    And Total balance is displayed
    And Quick action panel with Transfer, Deposit check and Add Contact button is displayed
    When user clicks Deposit check button
    Then Begin check deposit screen with Begin check deposit button is displayed
