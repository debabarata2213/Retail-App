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

  Scenario: [UN] Business Calendar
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
    Then user stays on Contacts list
    When user chooses first Account
    Then user is navigated to the "Transfer details" screen
    And From account, To account, Amount field and transfer description are displayed
    And From account and To account match the selected accounts
    When user enters amount
    And clicks "Schedule" tab in "When" section
    Then "Schedule" tab is selected
    When user clicks date field
    Then "Calendar" component is displayed
    When user chooses weekend or holiday date
    Then calendar component is closed
    And Schedule date is changed to selected
    When user clicks "Continue" button
    Then "Transfer options" screen with disabled SEPA payment type option is displayed
    And "Transfer options" screen has "No transfers options available" banner
    And user is not able to continue
    When user clicks "Continue" button
    Then user is not navigated to the next screen
    And Transfer options screen is still displayed
    And User cannot proceed with selected date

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
    When user enters amount
    And user click "Execution details" section
    Then Execution details section is displayed with Today, Schedule and Repeat tabs
    When user clicks "Schedule" tab
    Then "Schedule" tab is selected
    When user clicks date field
    Then "Calendar" component is displayed
    When user chooses weekend or holiday date
    Then calendar component is closed
    And Schedule date is changed to selected
    When user clicks "Save" button
    Then Transfer details screen is displayed
    And Execution date section contains selected date
    When user clicks "Continue" button
    Then Review transfer screen with error is displayed
    When user clicks back button
    Then Transfer details screen is displayed
    And Execution details section contains warning about weekend/holiday date
    And user is not able to continue
    When user clicks "Continue" button
    Then user is not navigated to the next screen
    And Transfer options screen is still displayed
    And User cannot proceed with selected date
