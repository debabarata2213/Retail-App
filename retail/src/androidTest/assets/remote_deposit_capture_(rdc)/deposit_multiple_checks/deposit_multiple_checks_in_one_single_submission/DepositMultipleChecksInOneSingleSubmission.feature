Feature: Deposit Multiple Checks

 Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg       | ref-mb-stg-     | Pass1234         |
      | mb-stable    | ref-mb-stable-  | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name   | Username        |
      | Super Persona    | emily Jones | emily           |
    And the login screen is displayed with fields "Username" and "Password"
    And the user tap on "Set up your app" button
    When the user enters "emily" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log in" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" page
    When the user taps on the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And the "Pay & Transfer" screen is displayed

@mobile-android-automated @us
  Scenario: Deposit multiple checks in one single submission -Valid check
    When the user taps on the "Deposit checks"
    And the user taps on the "Deposit a check" button in the Check Deposit menu
    And the user taps on "Begin check deposit" on the Tutorial screen
    Then the "Deposit into" screen is displayed with the list of accounts
    And the user selects an account from the list
    And the user enters an amount in the "Amount" field
    And the user taps the "Front Capture" button to scan the "Valid" front of the check
    And the user taps the "Back Capture" button to scan the "Valid" back of the check
    And the user taps the "Verify check" button
    Then the "Review" screen is displayed
    When the user taps the "Confirm and deposit" button
    Then the "Check Submitted Success" screen is displayed

@mobile-android-automated @us
   Scenario: Deposit multiple checks in one single submission - Rejected check
    When the user taps on the "Deposit checks"
    And the user taps on the "Deposit a check" button in the Check Deposit menu
    And the user taps on "Begin check deposit" on the Tutorial screen
    Then the "Deposit into" screen is displayed with the list of accounts
    And the user selects an account from the list
    And the user enters an amount in the "Amount" field
    And the user taps the "Front Capture" button to scan the "Rejected" front of the check
    And the user taps the "Back Capture" button to scan the "Rejected" back of the check
    And the user taps the "Verify check" button
    Then the "Rejected " screen is displayed

@mobile-android-automated @us
   Scenario: Deposit multiple checks in one single submission - Unverified check
    When the user taps on the "Deposit checks"
    And the user taps on the "Deposit a check" button in the Check Deposit menu
    And the user taps on "Begin check deposit" on the Tutorial screen
    Then the "Deposit into" screen is displayed with the list of accounts
    And the user selects an account from the list
    And the user enters an amount in the "Amount" field
    And the user taps the "Front Capture" button to scan the "UnVerified" front of the check
    And the user taps the "Back Capture" button to scan the "UnVerified" back of the check
    And the user taps the "Verify check" button
    Then the "UnVerified Check" screen is displayed
    And the user taps on "Confirm" button
    Then the "Review" screen is displayed
    When the user taps the "Confirm and deposit" button
    Then the "Check Submitted Success" screen is displayed

 @mobile-android-automated @us
   Scenario: Deposit multiple checks in one single submission - Edit Unverified check
    When the user taps on the "Deposit checks"
    And the user taps on the "Deposit a check" button in the Check Deposit menu
    And the user taps on "Begin check deposit" on the Tutorial screen
    Then the "Deposit a Check" screen is displayed
    Then the "Deposit into" screen is displayed with the list of accounts
    And the user selects an account from the list
    And the user enters an amount in the "Amount" field
    And the user taps the "Front Capture" button to scan the "UnVerified" front of the check
    And the user taps the "Back Capture" button to scan the "UnVerified" back of the check
    And the user taps the "Verify check" button
    Then the "UnVerified Check" screen is displayed
    And the user taps on "Edit check details" button
    Then the "Edit check details" screen is displayed
    And the user tap on "Continue" button in Edit check details screen
    And the user tap on "Confirm" button in UnVerified Check screen
    Then the "Review" screen is displayed
    When the user taps the "Confirm and deposit" button
    Then the "Check Submitted Success" screen is displayed