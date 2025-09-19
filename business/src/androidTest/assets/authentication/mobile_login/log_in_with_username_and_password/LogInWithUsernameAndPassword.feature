Feature: Mobile login

  @us @un
  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username        | Passcode   | Workspace Name                 |
      | Kristel Jewel (SEPA)    | ukristel    | 00888      | Coffee U Story Company Ltd (Single)U  |
      | Kristel Jewel           | kristel      | 00888      | Bory Cofee Company Ltd         |
    And user navigates to the login screen

  Scenario Outline: Log in with username and password
    Given the login form is displayed with fields "Username" and "Password"
    When the user enters "<Username>" into the "Username" field depending on <Flavor>
    And the user enters "<Password>" into the "Password" field
    And the user clicks the "Log in" button
    Then Create passcode screen is displayed
    When the user enters "<Passcode>" into the "Passcode" field
    Then Confirm passcode screen is displayed
    When the user enters "<Passcode>" into the "Passcode" field
    Then the user should be logged in successfully
    And the user should see "Well done" screen title with "Let's get started" button
    When user clicks "Let's get started" button
    Then the user is redirected to Workspace selection screen
    And the user should see Workspaces assigned to the user
    When user clicks "<Workspace Name>" workspace
    Then user is redirected to the Dashboard screen

    Examples:
      | Flavor | Username      | Password | Passcode | Workspace Name                |
      | UN     | ukristel  | Pass1234 | 00888    | Coffee U Story Company Ltd (Single)U |
      | US     | kristel    | Pass1234 | 00888    | Bory Cofee Company Ltd        |
