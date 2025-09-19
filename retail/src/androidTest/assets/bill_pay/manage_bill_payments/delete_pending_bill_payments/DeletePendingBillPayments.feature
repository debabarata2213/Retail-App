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
  # User should have already executed the test case to add a biller and make a bill payment
  # ex. execute test case ViewHistoricalAndScheduledBillPayments.feature
  Scenario: Delete pending bill payments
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
    And the user should see the Bill Pay page with the following 4 tabs:
      | Tab Name           |
      | Smart View         |
      | Pay Bills          |
      | Manage Billers     |
      | Settings           |
    And the user should see the following options under the "Smart View" screen:
      | Upcoming (next 7 days)              |
      | Later and Pending/Paid (Last 30 days) with payments |
    When the user taps on the 3 dots against a scheduled payment under the "Upcoming (next 7 days)" section in the Smart View tab
    Then the user should see the options ( e.g. View Activity, View| Edit Biller, Pay, Edit Payment and Delete Payment)
    And the user taps on the "Delete Payment" option
    Then a popup should open with:
      | Text                                 |
      | Would you like to delete this scheduled payment? |
    And the popup should have the following buttons:
      | Button                    |
      | Delete Scheduled Payment  |
      | Cancel                    |
    When the user taps on the "Delete Scheduled Payment" button
    Then the payment should be deleted successfully
