Feature: Initiate Payment

  @mobile-android-manual  @mobile-ios-manual
  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Flavour         | Full Name               | Username        | Passcode
      | Universal (UN)  | Kristel Jewel (SEPA)    | ukristel    | 00888
    And user has a configuration file for the new custom payment type
    """
    The Custom payment type configuration file is already available.
    In this file payment steps, payment components in each step should be specified
    and the corresponding business function for this payment type should be specified
    """
    And user adds this file in the Configuration folder in the app project
    And user adds new custom payment type in the configuration file
    """
    For iOS configuration should be placed in Business->Configuration->OmniPayments
    For Android configuration should be placed in business->src->main-><app_package>->journey->omnipayments
    """
    And user builds project (with xcode or android studio)
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ukristel" or "kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log in" button
    Then Create passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then Confirm passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" page

  Scenario: Configure the journey for a custom payment type
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Transfers" list screen is displayed
    And There is a floating "New transfer" button appears in the bottom of the screen
    When user clicks "New transfer" button
    Then "Choose transfer type" dialog is displayed
    And Dialog has new custom payment type option