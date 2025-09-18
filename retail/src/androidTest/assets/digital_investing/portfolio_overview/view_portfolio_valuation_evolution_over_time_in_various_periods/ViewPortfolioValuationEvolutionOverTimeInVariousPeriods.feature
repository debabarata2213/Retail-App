Feature: Portfolio Overview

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

  @partially-automated-android
  #Android: Verifying that Value over time chart values are updated after select specific period was
  #not automated since chart component does not provide access to internal elements to be inspected
  #and validated. Also for the same reason verifying that tooltip is displayed when click on a single
  #point value in the chart was not possible
  Scenario: View portfolio valuation evolution over time in various periods
    When the user cliks on the "Investing" button in the bottom navigation bar
    Then Investing Dashboard screen is displayed
    And Portfolio list is displayed
    When the user taps on "My Self Trading Portfolio" from Portfolio list
    Then Portfolio details screen is displayed
    And the user see Value over time chart for portfolio
    # period selection (1D/1M/6M/12M/YTD/All) should display price data for selected period
    When user clicks on 6M button from the Value over time's range date selection
    Then Value over time chart should display data for last 6 months period from now
    When user clicks on 12M button from the Value over time's range date selection
    Then Value over time chart should display data for last 12 months period from now
    When user clicks on one point of the chart line
    # date format depends on locale settings of the device
    #based on device locale settings value can be X,XXX.XX or X.XXX,XX
    Then tooltip with date as MMM YYYY and value as X,XXX.XX is displayed for the point selected
