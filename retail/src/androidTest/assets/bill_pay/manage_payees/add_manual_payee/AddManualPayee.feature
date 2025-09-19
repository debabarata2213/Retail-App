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
  Scenario: Add manual payee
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
    And the user taps on the "Manage Billers" tab
    Then Biller list is displayed with search field, "Add New Biller" button
    And the user taps on "Add New Biller"
    Then "Search" screen is displayed with "Add New Billers" section
    And in "Add New Billers" section search box is displayed
    And "Add Biller Manually" link is displayed below the "Unable to find your biller?" text
    When user tap on "Add Biller Manually" link
    Then "Add Biller Manually" screen should display
    When user Enter all the details and tap on "Add Biller" button
      | (Biller) Name   | Address          | City           | State          | ZipCode              |
      | Sample          | Any USA address  | Any USA city   | Any usa state  | Any 5 digit number   |
      | Sample 1        | 21-A             | New York       | New York       | 07008                |
    Then user should be able to see a Biller successfully added screen
    When user taps on Done button
    Then user should see the new payee added in "Manage Billers" screen
