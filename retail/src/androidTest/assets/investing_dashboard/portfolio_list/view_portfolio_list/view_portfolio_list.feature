Feature: Portfolio list
  Background:
    Given the available environments are:
      | Environment | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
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

  Scenario: View portfolio list
    When the user taps on the "Investing" button in the bottom navigation bar
    Then Dashboard screen is displayed
    And Portfolio list is displayed
    And items of Portfolio list are displayed with:
      | Portfolio type icon   | Icon                     |
      | Portfolio name        | My Self Trading Portfolio|
      #based on device locale settings amounts can be X,XXX.XX or X.XXX,XX
      | Portfolio balance     | X.XXX,XX                 |
      | Portfolio earnings    | X.XXX,XX                 |
      #based on device locale settings performance can be X,XX or X.XX
      | Portfolio performance | X,XX                     |
      | Portfolio sparkchart  | earnings chart           |
    And earnings and performance are dislpayed in red if are negatives or green if are possitives
    When the user taps on one Portfolio from Portfolio list
    Then Portfolio details screen is displayed