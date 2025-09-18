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
  Scenario: Receive billing information in the app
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
    And the user should see the Bill Pay screen with the following 4 tabs:
      | Tab Name         |
      | Smart View       |
      | Pay Bills        |
      | Manage Billers   |
      | Settings         |
    And the user taps on the "Manage Billers" tab
    And the user taps on "Add New Biller"
    When the user enters "Capital one" in the "Add new biller" text box
    And selects "Capital One" from the displayed results
    Then the "Find/Add Billers" screen should be displayed
    And the user provides the Zip code as "91716-0599"
    And provides a 16-digit account number starting with "415573" or "415912"
    And taps on the "Add Biller" button
    When the user selects an address checkbox and taps on the "Select this address" button
    Then the user should see the "Biller Successfully Added" success message
    And the user taps on the "Link eBill" link
    And taps on the "Link eBill" button to proceed
    And enters login ID as "MFA" and password as "valid"
    And taps on the "Continue" button
    And if a security challenge question is prompted
    Then the user enters the answer as "answer"
    Then the user should see the "Biller linked successfully" message
    And the user taps on the "Done" button
    When the user taps on the "Smart View" tab
    Then the user should see the due bill and amount to be paid under the "Upcoming (next 7 days)" section

