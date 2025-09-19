Feature: Aggregation
  Background:
    Given the available environments are:
      | Environment | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-     | Pass1234        |
      | mb-stable   | ref-mb-stable-  | Pass1234        |
    And the following test user is available:
      | Persona        | Full Name             | Username|
      | Super Persona  | Android US Automation | an-us  |
    And user has portfolios available
    When user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stg-and-us" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user taps the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen

  Scenario: View asset allocation across selected portfolios
    When the user taps on the "Investing" button in the bottom navigation bar
    Then Dashboard screen is displayed
    And Total allocation by type chart is displayed
    #based on device locale settings value can be XX.X (X.XX) or XX,XX (X,XX)
    And allocations type labels are displayed with name and total value with XX,XX (XX.XX%)
    When user taps on one segment the chart
    #date format depends on locale settings of the device
    #based on device locale settings value can be XX.X (X.XX) or XX,XX (X,XX)
    Then tooltip with allocation type name and value as XX,XK XX.XX% is displayed for the segment selected