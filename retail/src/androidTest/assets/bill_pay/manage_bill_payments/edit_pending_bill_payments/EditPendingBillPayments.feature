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
  Scenario: Edit pending bill payments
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
    When the user taps on the 3 dots against a scheduled payment under "Upcoming (next 7 days)" section in Smart View tab
    Then the user should see the options ( e.g. View Activity, View| Edit Biller, Pay, Edit Payment and Delete Payment)
    And the user taps on the "Edit Payment" option
    Then the user should navigate to the "Edit Scheduled Payment" screen
    When the user taps on the "Amount" field
    And the user updates the amount value
    And the user taps on the "Pay with" field's "Edit" button
    And the user selects a different bank account and taps on the "Continue" button
    Then the user taps on the "Send Date" and update the send date
    And the user taps on the "Frequency" field and updates the frequency to "Weekly"
    And the user scroll down and taps on the "Save Payment Details" button
    Then the user should be redirected to the "Smart View" tab
    And the user should see the updated payment amount, payment method and "Recurring Pay" in the "Smart View" screen
