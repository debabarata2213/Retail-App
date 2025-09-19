Feature: Portfolio Overview

  Background:
    Given the available environments are:
      | Environment | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona    | Full Name             | Username |
      | US Persona | Android US Automation | and-us   |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stg-and-us" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen

  Scenario: View Portfolio header with name, balance and key metrics
    When the user taps on the "Investing" button in the bottom navigation bar
    Then Investing Dashboard screen is displayed
    And Portfolio list is displayed
    When the user taps on "My Self Trading Portfolio" from Portfolio list
    Then Portfolio details screen is displayed
    And Portfolio header is displayed
    And user can see portfolio details:
      |Name                | My Self Trading Portfolio |
      # Last update date: depending on data could be "Updated: MMM dd, yyyy"
      |Last update date    | Updated: XXXXX hh:mm      |
      #based on device locale settings balance can be X,XXX.XX or X.XXX,XX
      |Balance             | X,XXX.XX                  |

    When user scroll down to the summary card
    And user can see summury card with folowing details:
      |total profit and loss | X.XX (X.XX%) |
      #based on device locale settings available cash can be X,XXX.XX or X.XXX,XX
      |available cash        | X,XXX.XX     |
      #based on device locale settings total invested can be X,XXX.XX or X.XXX,XX
      |total invested        | X,XXX.XX     |