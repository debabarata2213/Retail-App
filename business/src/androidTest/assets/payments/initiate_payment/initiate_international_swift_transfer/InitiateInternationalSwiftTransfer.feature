Feature: Initiate Payment

  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Flavour         | Full Name               | Username        | Passcode
      | USA (US)        | Kristel Jewel           | kristel      | 00888
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log in" button
    Then Create passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then Confirm passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" page

  Scenario: Initiate International SWIFT transfer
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
    When user clicks "New beneficiary" button
    Then user is navigated to the "Add new beneficiary" screen
    And Country, Name and account fields are displayed with no data
    When user enters NL as Country
    And user enters random Name
    And user enters IBAN (NL19BCKB7102518102)
    And user enters Swift code (BINGNL2A)
    And user clicks Continue button
    Then user is navigated to the "Transfer details" screen
    And From account, To account, Amount field, Standard and Urgent options are displayed
    When user enters amount
    And chooses Urgent payment type
    Then How fees are paid list is displayed
    And nothing is chosen in this field
    When user clicks this field
    Then "How fees are paid" dialog is displayed
    When user chooses "OUR" (I pay all fees) option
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