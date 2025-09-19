Feature: Market Discover

  Background:
    Given the available environments are:
      | Environment  | Prefix          | Default Password       |
      | mb-stg      | ref-mb-stg-      | Pass1234               |
      | mb-stable   | ref-mb-stable-   | Pass1234               |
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

  Scenario: View instrument's key stats and more info
    When the user taps on the "Investing" button in the bottom navigation bar
    Then Investing Dashboard screen is displayed
    And Portfolio list is displayed
    When the user taps on "My Self Trading Portfolio" from Portfolio list
    Then Portfolio details screen is displayed
    And search field is displayed
    When user clicks search field
    Then search screen is displayed
    When user types Adidas in search field
    Then the result search screen should be visible
    When user clicks on the Adidas instrument item from the search results
    Then user should be able to see instrument statistics
    #based on device locale settings values can be XX,XXX.XX or XX.XXX,XX
      |Day range     |x,xxx.xx - x,xxx.xx|
      |Open price    |x,xxx.xx           |
      |Previous close|x,xxx.xx           |

    And user should be able to see "About" section with:
      |ISIN       |DE000A1EWWW0            |
      |Market     |XETRA                   |
      |Currency   |EUR                     |
      |Category   |Consumer Goods          |
      |Description|Adidas AG is a German...|