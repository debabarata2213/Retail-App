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
  Scenario: View historical and scheduled bill payments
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
    And the user taps on the "Manage Billers" tab
    And the user taps on "Add New Biller"
    When the user enters "ACE" in the "Add new biller" text box
    And selects "Ace Sanitation" from the displayed results
    Then a "Find/Add Billers" screen should be displayed
    When the user provides the biller Zip code "68602-0383"
    And the user provides the account number "12345"
    And taps on the "Add Biller" button
    Then the user should see a "Biller Successfully Added" success message
    When the user taps on the "Done" button
    Then the added biller "Ace Sanitation" should be displayed under "Manage Billers"
    And the user taps on the "Pay Bills" tab
    And billers are displayed
    And the user enters an "Amount" in the Amount field for "Ace Sanitation" biller
    Then the "Review" button should appear below the "Search" bar
    When the user taps on the "Review" button
    Then the "Review and Pay" screen is displayed
    And the user taps on the "Edit Payment" button
    Then the "Edit Payment" screen is displayed
    When the user taps on the "Frequency" field
    And updates the "Frequency" to "Weekly" from the drop-down list
    And swipes down and taps on the "Save Payment Details" button at the bottom
    And taps on the "Pay Total" button
    Then the "Payment" confirmation screen is displayed
    When the user taps on the "Done" button
    Then the user is redirected to the "Pay Bills" screen
    And the user taps on the "Smart View" tab
    And the user should see the following options under the "Smart View" screen:
      | Upcoming (next 7 days)              |
      | Later and Pending/Paid (Last 30 days) with payments |
    Then the user should see the recently added scheduled payment updated in "Upcoming (next 7 days) and "Later payments"
