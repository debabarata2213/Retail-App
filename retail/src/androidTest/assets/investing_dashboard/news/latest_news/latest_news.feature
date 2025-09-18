Feature: News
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

  Scenario: Latest news
    When the user taps on the "Investing" button in the bottom navigation bar
    Then Dashboard screen is displayed
    When the user scroll down
    Then Latest News carrousel is displayed
    And View all button is displayed
    And up to six news cards are displayed
    And each news card is displayed with thumbnail, title, excerpt and "Read more" button
    When the user taps on View all button
    Then News and insights screen is displayed
    And a list of news cards are displayed
    And each news card is displayed with thumbnail, title, excerpt and arrow button
    When the user taps on arrow button for one of the news cards
    Then news full screen is displayed with thumbnail, title and body
    When the user taps on close button
    Then News and insights screen is displayed
    When the user taps on Back button
    Then Dashboard screen is displayed
    When the user scroll down
    Then Latest News carrousel is displayed
    When the user taps on "Read more" button for one of the news cards
    Then news full screen is displayed with thumbnail, title and body
    When the user taps on close button
    Then Dashboard screen is displayed