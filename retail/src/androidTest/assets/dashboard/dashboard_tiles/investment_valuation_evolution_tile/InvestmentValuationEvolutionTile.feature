Feature: Dashboard Tiles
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

  Scenario: Investment valuation evolution tile
    Then Dashboard Screen is displayed
    When user scrolls down
    Then Investments tile is displayed
    When user tap on Investment Valuation View All button
    Then Bottom navigation's Investing tab is selected
    And Investment screen with Value over time chart displayed
