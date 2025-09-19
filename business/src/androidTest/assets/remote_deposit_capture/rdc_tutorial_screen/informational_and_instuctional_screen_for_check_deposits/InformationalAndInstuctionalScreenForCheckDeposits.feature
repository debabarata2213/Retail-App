Feature: RDC Tutorial Screen

 Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg       | ref-mb-stg-     | Pass1234         |
      | mb-stable    | ref-mb-stable-  | Pass1234         |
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
  Scenario: Informational and Instructional screen for check deposits
    When the user taps on the "Checks" in top navigation tab
    And the user taps on the "Deposit a check" button in the Checks tab menu
    Then the "Tutorial" screen is displayed
    And verify Tutorial screen title "Capture a check using your phone camera" is displayed
    And verify the "Begin check deposit" button is displayed
