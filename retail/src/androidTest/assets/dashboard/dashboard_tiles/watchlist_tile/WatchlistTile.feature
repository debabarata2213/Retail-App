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

  Scenario: Watchlist tile
    Then Dashboard Screen is displayed
    When user scrolls down
    Then Watchlist tile is displayed
    And every list item should display instrument data:
      | Logo            | logo         |
      | Instrument name | Adidas AG    |
      | ticker          | ADS          |
      #based on device locale settings price can be X,XXX.XX or X.XXX,XX
      | Price           | X,XXX.XX     |
      #based on device locale settings performance can be XX.XX or XX,XX
      | Performance     | XX.XX        |
    When user clicks on any instrument item
    Then user is redirected to instrument details page
    When the user clicks back button
    Then Dashboard Screen is displayed
