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
  Scenario: Enroll in eBills for a given payee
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
    And the user should see the Bill Pay screen with 4 tabs:
      | Tab Name        |
      | Smart View      |
      | Pay Bills       |
      | Manage Billers  |
      | Settings        |
    And the user taps on the "Manage Billers" tab
    And the user taps on "Add New Biller"
    When the user enters "ACE" in the "Add new biller" text box
    And selects "Ace Sanitation" from the displayed results
    Then a "Find/Add Billers" screen should be displayed
    When the user provides the biller Zip code "68602-0383"
    And the user provides the account number "12345"
    And the user taps on the "Add Biller" button
    Then the user should see a "Biller Successfully Added" success message
    When the user taps on the "Done" button
    Then the added biller should be displayed under "Manage Payees" with an "Enroll in eBill" link
    When the user taps on the "Enroll in eBill" link
    Then a "Link eBill" screen should be displayed
    When the user enters any 5-digit account number and taps on "Continue"
    Then a "Linking an eBill" screen should be displayed
    When the user taps on the "Link eBill" button
    Then an "Account Details" screen should be displayed
    When the user enters the account details and taps on "Continue"
      | Account Type     | Flow            | Error Code  |
      | UTILITY_ACCOUNT  | SINGLE_QUESTION | NO_ERROR    |
    Then the user should see the "Security Question" page
    When the user provides the security question answers and taps on "Continue"
      | Security Question                                  | Answer   |
      | Finovera SQ: Which company do you work for?        | Finovera |
      | Finovera SQ: What was your first car?              | mustang  |
    Then the user should see a "Biller Successfully Linked" message
    When the user taps on the "Done" button
    Then a notification "Successfully linked eBill" should be displayed
    And the user should be redirected to the "Smart View" screen
    Then the user taps on the "Manage Billers" tab
    And the user should see an "EBill" header in the biller section indicating successful enrollment
