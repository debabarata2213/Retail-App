Feature: Order initiation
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

  Scenario: View Market status
    When the user taps on the "Investing" button in the bottom navigation bar
    Then Investing Dashboard screen is displayed
    And Portfolio list is displayed
    When the user taps on "My Self Trading Portfolio" from Portfolio list
    Then Portfolio details screen is displayed
    And search field is displayed
    When user tap search field
    Then search screen is displayed
    When user types "Continental AG" in search field
    Then the result search screen should be visible
    When the user clicks on the "Continental AG" instrument item from the search results
    Then instrument details screen is displayed for selected instrument
    And bottom sticky footer is displayed with:
      |Market open/close icon | open/close icon                                                          |
      |Market open/close time | Market is open until HH:mm / Market is closed until MMM dd ,yyyy - HH:mm |
    When user tap on Trade button
    Then Select option popup should be displayed
    When user tap on Buy instrument option
    Then Buy market order screen is displayed
    And bottom sticky footer is displayed with:
      |Market open/close icon | open/close icon                                                          |
      |Market open/close time | Market is open until HH:mm / Market is closed until MMM dd ,yyyy - HH:mm |