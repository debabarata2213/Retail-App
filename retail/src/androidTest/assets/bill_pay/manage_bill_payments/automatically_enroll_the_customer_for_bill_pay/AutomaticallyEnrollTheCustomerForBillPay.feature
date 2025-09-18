Feature: Manage Bill Payments

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg       | ref-mb-stg-     | Pass1234         |
      | mb-stable    | ref-mb-stable-  | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name   | Username        |
      | Super Persona    | Paolo Doe   | paolo           |
    And the login screen is displayed with fields "Username" and "Password"
    And the user tap on "Set up your app" button
    When the user enters "paolo" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log in" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" page

  @mobile-android-manual @us
  # To validate the "Smart View" screen, Manage Bill Payment feature test cases should be executed
  # ex. execute test case ViewHistoricalAndScheduledBillPayments.feature
  Scenario: Automatically enroll the customer for bill pay
    Given the user taps on "Move Money" in bottom navigation
    Then the "Pay & Transfer" screen is displayed with the following options:
      | Make a Transfer        |
      | Send money to someone  |
      | Send money to member   |
      | Bill pay               |
      | Deposit checks         |
    And the user taps on "Bill pay" button
    Then the user should be redirected to the "Bill Pay" page
    And the user should see the "Bill Pay" screen title
    And the user should see "Default Payment Method" screen (Displayed for first time setup only)
    And user select any account from the list and tap on "Save and Continue" (Displayed for first time setup only)
    And the user should see the Bill Pay page with the following 4 tabs:
      | Tab Name           |
      | Smart View         |
      | Pay Bills          |
      | Manage Billers     |
      | Settings           |
    And the user should see the following options under the "Smart View" screen:
      | Upcoming (next 7 days)              |
      | Later and Pending/Paid (Last 30 days) with payments |
    When the user taps on the "Back" button
    Then the user should be navigated to the "Move Money" screen
