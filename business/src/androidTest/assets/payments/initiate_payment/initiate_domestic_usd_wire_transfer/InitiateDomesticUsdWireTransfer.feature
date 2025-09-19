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

  Scenario: Initiate domestic USD wire transfer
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
    When user chooses Account with USD currency
    Then user is navigated to "To Account" list
    And To Account list has search field and list of accounts
    And To account list has "New payee" button
    When user chooses contact from the "To account" list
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
