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

  Scenario: Cancel a pending order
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
    When user tap on Trade button
    Then Select option popup should be displayed
    When user tap on Buy instrument option
    Then Buy market order screen is displayed
    When user fills in Shares input value with "1"
    And user tap on Review order button
    Then Review market order Screen is displayed
    When user taps Place order button
    Then user should navigate to Success Screen
    When the user taps the "Check Order" button
    Then the Order Details screen should be displayed
    And the order should have status "Pending"
    When the user taps the "Cancel Order" button
    Then cancel pending order confirmation popup is displayed
    When the user taps on "Yes, cancel" button
    Then the order status should be "Canceled"
    And the cancelation reason "Order rejected Investor requested the order cancellation" should be visible