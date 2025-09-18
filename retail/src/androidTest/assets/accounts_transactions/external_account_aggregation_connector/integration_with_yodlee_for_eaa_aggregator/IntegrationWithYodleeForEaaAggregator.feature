Feature: External Account Aggregation Connector

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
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
    And dashboard elements are displayed such as accounts tile, latest transactions tile, bottom and header navigation bars etc.

  Scenario: Integration With Yodlee For Eaa Aggregator
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then "Accounts List" screen is displayed with "Quick Actions" buttons like "Link External Account, Edit Accounts,  Manage Direct Deposit"
    When the user taps on the "Link External Account" button from "Quick Actions" buttons
    And the "Web View" contains financial institution list will be displayed with a search financial institution field on top of the list
