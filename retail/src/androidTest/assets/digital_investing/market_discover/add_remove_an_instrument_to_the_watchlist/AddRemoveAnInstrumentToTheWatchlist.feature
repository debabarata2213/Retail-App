Feature: Market Discover
  Background:
    Given the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Persona    | Full Name             | Username|
      | US Persona | Android US Automation | and-us  |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stg-and-us" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen

  Scenario: Add/remove an instrument to the watchlist
    When the user taps on the "Investing" button in the bottom navigation bar
    Then Investing Dashboard screen is displayed
    And Portfolio list is displayed
    When the user taps on "My Self Trading Portfolio" from Portfolio list
    Then Portfolio details screen is displayed
    And the user taps the search field
    And the user searches for "Adidas AG"
    And the user selects the instrument from the search results
    Then the instrument details screen is displayed

    When the star icon is already selected
    Then the user taps the star icon
    And the star icon becomes unselected

    But when the star icon is not selected
    Then the user taps the star icon
    And the star icon becomes selected