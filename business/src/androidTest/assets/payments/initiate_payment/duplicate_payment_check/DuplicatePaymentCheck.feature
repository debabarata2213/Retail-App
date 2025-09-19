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

  Scenario: [UN] Duplicate payment check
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
    When user enters amount
    And clicks "Continue" button
    Then "Transfer options" screen with SEPA payment type option is displayed
    And SEPA (Standard) option is selected by default
    And Continue button is displayed
    When user clicks "Continue" button
    Then Review transfer screen is displayed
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
    And There is a floating "New transfer" button appears in the bottom of the screen
    When user creates second transfer with the same data as before
    And user clicks "New transfer" button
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
    When user enters the same amount as for first payment
    And clicks "Continue" button
    Then "Transfer options" screen with SEPA payment type option is displayed
    And SEPA (Standard) option is selected by default
    And Continue button is displayed
    When user clicks "Continue" button
    Then Review transfer screen is displayed
    And Potential duplicate banner with View duplicate button is displayed
    When user clicks View duplicate button
    Then "Potential duplicate" screen is displayed
    And "Potential duplicate" screen has created by section, accounts and amount same as for first payment
    When user closes Potential duplicate screen
    Then Review transfer screen is displayed again
    When user clicks Submit button
    Then System alert is displayed with "Submit" and "Submit & Approve" buttons
    When user clicks "Submit" button
    Then Authorize screen is displayed with passcode/faceId option
    When user authorize transfer (with passcode or faceId)
    Then "Transfer Submitted" screen is displayed
    And "Transfer Submitted" screen has "Done" and "New transfer" buttons
    When user clicks "Done" button
    Then user is navigated to the "Transfers" list screen

  Scenario: [US] Duplicate payment check
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Transfers" list screen is displayed
    And There is a floating "New transfer" button appears in the bottom of the screen
    When user clicks "New transfer" button
    Then "Choose transfer type" dialog is displayed
    And Dialog has options "Domestic - Wire"
    When user chooses "Domestic - Wire" option
    Then user is navigated to the "From account" list
    And From Account list has search field and list of accounts
    When user chooses first Account with USD currency
    Then user is navigated to "To Account" list
    And To Account list has search field and list of accounts
    And To account list has "New payee" button
    When user chooses first contact from the "To account" list
    Then user is navigated to the "Payee details" screen
    And Payee details screen has "Payee name", "Payee account number" fields
    When user clicks "Continue" button
    Then "Transfer details" screen is displayed
    And From account, To account, Amount field, Payment options and Continue button are displayed
    When user enters amount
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
    And There is a floating "New transfer" button appears in the bottom of the screen
    When the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Transfers" list screen is displayed
    And There is a floating "New transfer" button appears in the bottom of the screen
    When user clicks "New transfer" button
    Then "Choose transfer type" dialog is displayed
    And Dialog has options "Domestic - Wire"
    When user chooses "Domestic - Wire" option
    Then user is navigated to the "From account" list
    And From Account list has search field and list of accounts
    When user chooses first Account with USD currency (the same as for first payment)
    Then user is navigated to "To Account" list
    And To Account list has search field and list of accounts
    And To account list has "New payee" button
    When user chooses first contact from the "To account" list (the same as for first payment)
    Then user is navigated to the "Payee details" screen
    And Payee details screen has "Payee name", "Payee account number" fields
    When user clicks "Continue" button
    Then "Transfer details" screen is displayed
    And From account, To account, Amount field, Payment options and Continue button are displayed
    When user enters the same amount as for first payment
    And clicks "Continue" button
    Then "Review transfer" screen is displayed
    And Potential duplicate banner with View duplicate button is displayed
    When user clicks View duplicate button
    Then "Potential duplicate" screen is displayed
    And "Potential duplicate" screen has created by section, accounts and amount same as for first payment
    When user closes Potential duplicate screen
    Then Review transfer screen is displayed again
    When user clicks "Submit" button
    Then Authorize screen is displayed with passcode/faceId option
    When user authorize transfer (with passcode or faceId)
    Then "Transfer Submitted" screen is displayed
    And "Transfer Submitted" screen has "Done" and "New transfer" buttons
    When user clicks "Done" button
    Then user is navigated to the "Transfers" list screen
