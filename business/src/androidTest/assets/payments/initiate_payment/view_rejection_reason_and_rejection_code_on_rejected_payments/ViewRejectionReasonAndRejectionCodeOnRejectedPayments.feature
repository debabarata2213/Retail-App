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
    And Limit for the transaction amount for any user is set to 100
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

  Scenario: [UN] View rejection reason and rejection code on rejected payments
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
    When user enters amount bigger than transaction limit (i.e. 101)
    And clicks "Continue" button
    Then "Transfer options" screen with SEPA payment type option is displayed
    And Continue button is displayed
    When user clicks "Continue" button
    Then "Review transfer" screen is displayed
    And From account, To account, Transfer Amount section and Submit button are displayed
    When user clicks "Submit" button
    Then System alert is displayed with "Submit" and "Submit & Approve" buttons
    When user clicks "Submit" button
    Then "Transfer Rejected" with Done button screen is displayed
    And Rejection reason and rejection code (i.e. Limit breach) are displayed
    When user clicks "Done" button
    Then user is navigated to the "Transfers" list screen

