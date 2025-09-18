Feature: Customize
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

  Scenario: Modify portfolio to display
    When the user taps on the "Investing" button in the bottom navigation bar
    Then Dashboard screen is displayed
    When the user taps on Customize button
    Then Customize dashboard screen is displayed
    And customize header description is displayed
    And "Select all" button is displayed
    And a list of portfolio is displayed with:
      | Portfolio name    | My Self Trading Portfolio |
      #based on device locale settings balance can be X,XXX.XX or X.XXX,XX
      | Portfolio balance | X.XXX,XX                  |
    And if portfolio is in an inactive state an Inactive label is displayed
    When the user select "My Self Trading Portfolio" portfolio
    Then "My Self Trading Portfolio" Portfolio Status is Selected
    And statuses for the other portfolios are 'Not selected'
    And the user taps on "Apply changes" button
    Then Dashboard screen is displayed
    And aggregated balance and performance card is displayed with information of selected portfolios
    And Total value chart is displayed with information of selected portfolios
    And Total allocation by type chart is displayed with information of selected portfolios
    And Portfolio list is displayed with information of selected portfolios
    And Latest News carrousel is displayed