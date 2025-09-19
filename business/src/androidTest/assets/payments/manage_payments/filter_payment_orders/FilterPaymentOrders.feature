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
    And payment with Entered status is already added
    # new payment can be created with mobile app
    # in automation, payment is created before test execution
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

  Scenario: Filter payment orders
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Transfers" list screen is displayed
    And there will be a search field and filter icon above the transfers list
    When User clicks the filter button
    Then Filter screen is displayed
    When User set date and amount filters, toggle status to Entered
    And clicks Show result button
    Then User is navigated back to transfers list
    And Filter chips are displayed
    And Only one rejected transfer is displayed on the list
    When User clicks "x" button on amount filter chip
    Then Result list is refreshed
