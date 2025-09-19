Feature: Filter Account Statements

  @mobile-android-manual @mobile-ios-manual @us @un
  Scenario: Filter By Date And Statement Category
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona                          | Full Name               | Username        |
      | Super Persona                     | Kristelcfo              | kristel          |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as accounts tile, latest transactions tile, bottom and header navigation bars etc.
    And the user taps on the "Accounts" button in the bottom navigation bar

    When the user taps on the "Statements" button from Header Navigation
    Then the "Account Statements" screen is displayed successfully
    And the date, the statement category and the description per statement displayed in the statement list
    And the user gets the first statement category from the list to use it in the filter statements screen for example "Monthly Statements"

    When the user taps on the "Filter" button
    And the user selects the first statement category got from the statement list for example "Monthly Statements"
    And the user applies the filters
    Then displayed statements should contain only items with "Monthly Statements" category