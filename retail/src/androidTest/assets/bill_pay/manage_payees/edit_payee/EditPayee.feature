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
  # User should have already executed the test case to add a biller
  # ex. execute test case AddElectronicPayee.feature
  Scenario: Edit payee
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
      | Tab Name         |
      | Smart View       |
      | Pay Bills        |
      | Manage Billers   |
      | Settings         |
    When the user taps on the "Manage Billers" tab
    Then the user should be able to see the list of billers
    When the user taps on the "View/Edit Biller" option for any biller
    Then the user should be navigated to the "View/Edit Biller" screen
    When the user taps on the "Edit" button in the "Biller Information" section
    And updates the "Nick Name" field to "SampleNick"
    And taps on the "Save Change" button
    Then the user should be redirected back to the "View/Edit Biller" screen
    And the user scrolls down to the bottom of the screen
    And taps on the "Edit" button in the "Payment Method" section
    And selects a different account by tapping the "checkbox" in the "Select Payment Method" screen
    And taps on the "Save Payment Method" button
    And taps on the "Back" button at the bottom of the screen
    Then the user should be navigated back to the "Manage Billers" screen
    And the updated biller details with the new "Nick Name" and selected "Account Number" should be displayed
