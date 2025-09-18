Feature: Pay Bills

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
  # User should have already executed the test case to add a biller
  # ex. execute test case AddElectronicPayee.feature
  Scenario: Schedule bill payment
    Given the user taps on "Move Money" in bottom navigation
    Then the "Pay & Transfer" screen is displayed with the following options:
      | Make a Transfer        |
      | Send money to someone  |
      | Send money to member   |
      | Bill pay               |
      | Deposit checks         |
    And the user taps on "Bill pay" button
    Then the user should be redirected to the "Bill Pay" screen
    And the user should see the "Bill Pay" screen title
    And the user should see the Bill Pay screen with the following 4 tabs:
      | Tab Name           |
      | Smart View         |
      | Pay Bills          |
      | Manage Billers     |
      | Settings           |
    When the user taps on the "Manage Billers" tab
    Then the user should be able to see the list of billers
    When the user taps on the "Pay" button next to any biller
    Then the user should be navigated to the "Make a Payment" screen
    When the user enters any value in "Amount" field
    And the user swipes down and taps on the "Review and Pay" button
    And the user taps on the "Edit Payment" button
    Then the "Edit Payment" screen is displayed
    When the user taps on the "Frequency" field
    And updates the "Frequency" to "Weekly" from the drop-down list
    And swipes down and taps on the "Save Payment Details" button at the bottom
    And taps on the "Pay Total" button
    Then the "Payment" confirmation screen is displayed
    When the user taps on the "Done" button
    Then the user is redirected to the "Manage Billers" screen
    When user tap on the "Smart View" tab
    Then the new payment should appear in the "Scheduled Payments" section
