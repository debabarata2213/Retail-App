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

  Scenario: View aggregated balance and performance across selected portfolios
    When the user taps on the "Investing" button in the bottom navigation bar
    Then Dashboard screen is displayed
    And "Total balance XX portfolio" label is displayed
    And currency flag is displayed
    #based on device locale settings balance can be X,XXX.XX or X.XXX,XX
    And aggregated balance is displayed with X.XXX,XX
    #based on device locale settings performance and earnings can be X.XXX,XX (X,XX) or X,XXX.XX (X.XX)
    And aggregated earnings and performance are displayed with +/-X.XXX,XX (+/-X,XX%)
    And aggregated earnings and performance are dislpayed in red if are negatives or green if are possitives