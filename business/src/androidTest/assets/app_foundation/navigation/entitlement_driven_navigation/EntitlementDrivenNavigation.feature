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

  Scenario: Entitlement-driven navigation
    Given the user should be logged in successfully
    And the user should see "Well done" screen title with "Let's get started" button
    When user clicks "Let's get started" button
    Then the user is redirected to Workspace selection screen
    And the user should see Workspaces assigned to the user
    When user clicks "<Workspace Name>" workspace
    Then user is redirected to the Dashboard screen
    And bottom navigation bar is displayed with Home, Move Money and Accounts tabs
    When user clicks "Move Money" tab
    Then user is redirected to Move Money screen
    And user can see Transfers, Batches and Contacts tabs
    And Transfers tab is selected
    And Payments list is displayed
    When user clicks Batches tab
    Then Batches list is displayed
    When user clicks Contacts tab
    Then Contacts list is displayed
    When user clicks "Accounts" tab
    Then user is redirected to Accounts screen