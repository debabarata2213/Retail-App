Feature: Manage Payees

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
  # User should have executed the "EnrollInEbillsForAGivenPayee.feature" test case to enroll the ebill first to execute the cancel test case.
  Scenario: Cancel the eBill enrollment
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
      | Tab Name        |
      | Smart View         |
      | Pay Bills          |
      | Manage Billers     |
      | Settings           |
    When the user taps on the "Manage Billers" tab
    And the user taps on the 3 dots on any eBill-enabled biller and selects "View/Edit Biller"
    And the user navigates to the "View/Edit Biller" screen
    When the user taps on the "E-Bill" toggle
    Then a confirmation popup should be displayed with the following options:
      | Option                  |
      | Confirm                 |
      | Cancel and go back      |
    When the user taps on the "Confirm" button
    And the user taps on the "Back" button on the View/Edit Biller screen
    Then the user should navigate to the "Manage Billers" screen
    And the "Enroll to E-Bill" link should be displayed against the edited biller
