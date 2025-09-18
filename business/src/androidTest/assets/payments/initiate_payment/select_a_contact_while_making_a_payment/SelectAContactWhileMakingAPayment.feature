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

  Scenario: [UN] Select a contact while making a payment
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
    And Contact name, Contact account number and bank name are displayed
    When user clicks "Continue" button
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
    And From account and To account match the selected accounts

  Scenario: [US] Select a contact while making a payment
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
    And From account and To account match the selected accounts
    And Continue button is displayed
    When user clicks continue button
    Then Review transfer screen is displayed
    And From account and To account match the selected accounts
