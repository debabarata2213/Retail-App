Feature: Initiate Payment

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
    And the user clicks the "Log in" button
    Then Create passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then Confirm passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" page

  Scenario: [UN] Send an urgent payment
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
    When user chooses Account with EUR currency
    Then user is navigated to "To Account" list
    And To Account list has search field and list of accounts
    And To account list has "Contacts" and "Own accounts" tabs
    When user stays on Contacts tab
    And user chooses contact from the "To account" list
    Then Contact/Beneficiary details screen are displayed
    When user clicks "Continue" button
    Then user is navigated to the "Transfer details" screen
    And From account, To account, Amount field, When section and transfer description are displayed
    When user changes currency to USD
    And user enters amount
    When user choose International Urgent payment type
    Then How fees are paid list is displayed
    And nothing is chosen in this field
    When user clicks this field
    Then "How fees are paid" dialog is displayed
    When user chooses "BEN" (Beneficiary pays all fess) option
    Then user is navigated to the "Transfer options" screen again
    And How fees are paid field is filled with "Beneficiary pays all fees" option
    When user clicks "Continue" button
    Then Transfer details screen is displayed
    And Purpose of payment, message to beneficiary bank and bank routing options are displayed as optional fields
    When user clicks Continue button
    Then "Review transfer" screen is displayed
    And "International - standard" payment type is displayed at the top of the screen
    And From account, To account, Transfer Amount section and Submit button are displayed
    When user clicks "Submit" button
    Then System alert is displayed with "Submit" and "Submit & Approve" buttons
    When user clicks "Submit" button
    Then Authorize screen is displayed with passcode/faceId option
    When user authorize transfer (with passcode or faceId)
    Then "Transfer Submitted" screen is displayed
    And "Transfer Submitted" screen has "Done" and "New transfer" buttons
    When user clicks "Done" button
    Then user is navigated to the "Transfers" list screen

  Scenario: [US] Send an urgent payment
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Transfers" list screen is displayed
    And There is a floating "New transfer" button appears in the bottom of the screen
    When user clicks "New transfer" button
    Then "Choose transfer type" dialog is displayed
    And Dialog has options "Foreign Wire"
    When user chooses "Foreign Wire" option
    Then user is navigated to the "From account" list
    And From Account list has search field and list of accounts
    When user chooses Account with USD currency
    Then user is navigated to "To Account" list
    And To Account list has search field and list of accounts
    And To account list has "New beneficiary" button
    When user chooses contact from the "To account" list
    Then user is navigated to the "Transfer details" screen
    And From account, To account, Amount field, Standard and Urgent options are displayed
    When user enters amount
    And chooses Urgent payment type
    Then How fees are paid list is displayed
    And nothing is chosen in this field
    When user clicks this field
    Then "How fees are paid" dialog is displayed
    When user chooses "BEN" (Beneficiary pays all fess) option
    Then user is navigated to the "Transfer details" screen
    And clicks "Continue" button
    Then "Review transfer" screen is displayed
    And From account, To account, Transfer Amount section and Submit button are displayed
    When user clicks "Submit" button
    Then Authorize screen is displayed with passcode/faceId option
    When user authorize transfer (with passcode or faceId)
    Then "Transfer Submitted" screen is displayed
    And "Transfer Submitted" screen has "Done" and "New transfer" buttons
    When user clicks "Done" button
    Then user is navigated to the "Transfers" list screen