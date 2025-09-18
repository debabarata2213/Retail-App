Feature: Navigation

  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username    | Passcode   | Workspace Name                        |
      | Kristel Jewel (SEPA)    | ukristel    | 00888      | Coffee U Story Company Ltd (Single)U  |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ukristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log in" button
    Then Create passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then Confirm passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then the user should be logged in successfully
    And the user should see "Well done" screen title with "Let's get started" button
    When user clicks "Let's get started" button
    Then the user is redirected to Workspace selection screen
    And the user should see Workspaces assigned to the user
    When user clicks "<Workspace Name>" workspace
    Then user is redirected to the Dashboard screen

  Scenario: Tab Header navigation including configurable profile menu, notification entry point, and header sub-tabs
    Given bottom navigation bar is displayed with Home, Move Money and Accounts tabs
    And User profile avatar and notifications icon are displayed
    When user clicks notifications icon
    Then user is redirected to Notifications screen
    And back icon is displayed
    When user clicks back icon
    Then user is redirected to Dashboard screen
    When user clicks User profile avatar
    Then user is redirected to Profile screen
    And back icon is displayed
    When user clicks back icon
    Then user is redirected to Dashboard screen