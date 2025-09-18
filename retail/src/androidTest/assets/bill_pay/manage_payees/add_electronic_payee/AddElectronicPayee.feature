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
  Scenario: Add electronic payee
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
      | Tab Name        |
      | Smart View         |
      | Pay Bills          |
      | Manage Billers     |
      | Settings           |
    And the user taps on the "Manage Billers" tab
    And "Add a New Biller" button (Displayed only if no biller added for user)
    Then Biller list is displayed with search field, "Add New Biller" button (Displayed for biller already exist)
    And the user taps on "Add New Biller"
    Then "Search" screen is displayed with "Add New Billers" section
    And in "Add New Billers" section search box is displayed
    When the user enters "ACE" in the "Add new biller" search box
    Then search result list is displayed with "Ace Sanitation" position
    And selects "Ace Sanitation" from the displayed results
    Then a "Find/Add Billers" screen should be displayed
    When the user provides the biller Zip code "68602-0383"
    And the user provides the account number "12345"
    And taps on the "Add Biller" button
    Then the user should see a "Biller Successfully Added" success message
    When the user taps on the "Done" button
    Then the added biller "Ace Sanitation" should be displayed under "Manage Billers"
