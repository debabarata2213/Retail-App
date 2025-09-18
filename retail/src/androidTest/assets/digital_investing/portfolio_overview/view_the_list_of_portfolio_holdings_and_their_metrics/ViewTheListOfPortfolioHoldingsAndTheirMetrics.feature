Feature: Portfolio Overview
  Background:
    Given the available environments are:
      | Environment | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona    | Full Name             | Username |
      | US Persona | Android US Automation | and-us   |
    And user has a portfolio with "Continental AG", "Basf SE", "Deutsche Post AG" and "Deutsche Telekom AG" holdings
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stg-and-us" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen

  Scenario: View the list of portfolio holdings and their metrics
    When the user taps on the "Investing" button in the bottom navigation bar
    Then Investing Dashboard screen is displayed
    And Portfolio list is displayed
    When the user taps on "My Self Trading Portfolio" from Portfolio list
    Then Portfolio details screen is displayed
    When user scroll to down
    Then Holdings card is displayed
    And user can see Holdings card with the list of available holdings
    And every list item should display holding data:
      | Logo            | logo     |
      | Instrument name | Basf SE  |
      #based on device locale settings total value can be X,XXX.XX or X.XXX,XX
      | Total value     | X,XXX.XX |
      #based on device locale settings price can be X,XXX.XX or X.XXX,XX
      | Price           | X,XXX.XX |
      #based on device locale settings performance can be XX.XX or XX,XX
      | Performance     | XX.XX    |

    Then the user should be able to see "View all" link
    When user clicks on "View all" link
    Then user is navigated to the Holdings screen
    And every list item should display holding data:
      | Logo            | logo     |
      | Instrument name | Basf SE  |
      #based on device locale settings total value can be X,XXX.XX or X.XXX,XX
      | Total value     | X,XXX.XX |
      #based on device locale settings price can be X,XXX.XX or X.XXX,XX
      | Price           | X,XXX.XX |
      #based on device locale settings performance can be XX.XX or XX,XX
      | Performance     | XX.XX    |