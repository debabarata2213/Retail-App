Feature: RDC History

 Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg       | ref-mb-stg-     | Pass1234         |
      | mb-stable    | ref-mb-stable-  | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name   | Username        |
    And the following test user is available:
      | Persona          | Full Name   | Username        |
      | Super Persona    | Kristelcfo  | kristel         |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log in" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" page
    When the user taps on the "Move Money" button
    Then the user is redirected to the "Move Money" hub

@mobile-android-automated @us
  Scenario: View historical list of deposited checks
   When the user taps on the "Checks" in top navigation tab
   And the user taps on the "Deposit history"
   Then verify the Deposit history screen is displayed
   When the user taps on a remote deposit history transaction from the list
   Then verify the following deposit details are displayed:
     | Account number       |
     | Confirmation number  |
     | Check number         |
     | Date of submission   |
     | Check images         |
   When the user taps on "See Front & back" in deposit details
   Then verify the check images are shown for "Front of the check"
   When user swipe to the right of the screen
   Then verify the check images are shown for "Back of the check"
