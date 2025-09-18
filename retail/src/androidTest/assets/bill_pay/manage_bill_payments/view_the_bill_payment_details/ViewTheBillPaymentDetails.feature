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
  # i.e test case ViewHistoricalAndScheduledBillPayments.feature
  Scenario: View the bill payment details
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
    And user able to see payments under "Smart View" tab
    When user tap on 3 dots corresponding to any payment and tap on "View Activity"
    Then user should navigate to "Payment Activity" screen which has all the details of that payment such as:
      | Payment Details |
      | Scheduled Payments |
      | Payment History |
      | Biller details |
