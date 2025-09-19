Feature: Download & Share Account Statements

  @mobile-android-manual @mobile-ios-manual @us @un
  Scenario: Share e-statements using the native mobile function
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona                          | Full Name               | Username        |
      | Super Persona                     | Paolo Doe               | paolo           |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-paolo" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as accounts tile, latest transactions tile, bottom and header navigation bars etc.
    And the user taps on the "Accounts" button in the bottom navigation bar
    When the user taps on the first account from the list
    And the user taps on the "Statements" button
    Then the "Account Statements" screen is displayed
    And the date, the statement category and the description per statement displayed in the list

    When the user taps on the first statement from the list
    Then the PDF statement and the share button are displayed successfully

    When the user taps on the share button
    Then the bottom sheet with share options are displayed

