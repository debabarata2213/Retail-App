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

  Scenario: Search for existing payment orders
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Transfers" list screen is displayed
    When User tap the Search field above the transfers list
    Then search screen is displayed
    When Enter a valid keyword which matches any one of the Payment list item
    Then result list is not empty (contains payments which satisfy given search condition)
    When User click "p1" mark (for Android) or Cancel button (for iOS) (p1 = "X")
    Then the search box must be cleared and the payment list must be restored to its initial state in both tabs
    When User retype the search keyword
    Then The search result list is being populated dynamically as per the typed keyword

  Scenario: Search for non existing payment orders
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Transfers" list screen is displayed
    When User tap the Search field above the transfers list
    Then search screen is displayed
    And Enter a valid keyword that doesn't match any one of the Payment list item
    Then No Result found error should be displayed
