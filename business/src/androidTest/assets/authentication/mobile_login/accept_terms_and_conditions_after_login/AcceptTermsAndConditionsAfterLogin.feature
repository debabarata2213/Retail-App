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
    And user has "Accept T&Cs" action required on next login
    """
    This has to be set in Employee app, Login & security section
    To access employee app:
    open https://employee.<Environment>.reference.azure.backbaseservices.com
    e.g. https://employee.mb-stable.reference.azure.backbaseservices.com
    login with <Prefix>+fisa01 and <Default Password>
    e.g. ref-mb-stable-fisa01 and Pass1234
    type <Prefix>+<Username> in Username field and click Find user
    e.g. ref-mb-stable-ukristel
    Click user in results list and click "Open Profile" button
    Click "Login & security" section in the aside menu
    Enable switch "Accept T&Cs" in "Actions on next login" section and click "Save"
    """
    And user navigates to the login screen

  Scenario: Accept terms and conditions after login
    Given the login form is displayed with fields "Username" and "Password"
    When the user enters "ukristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log in" button
    Then Create passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then Confirm passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then Terms and Conditions screen is displayed
    And "Please confirm you have read and accept our new terms and conditions" checkbox is displayed
    And Done button is displayed
    When user clicks above checkbox
    And user clicks Done button
    Then the user should be logged in successfully
    And the user should see "Well done" screen title with "Let's get started" button
    When user clicks "Let's get started" button
    Then the user is redirected to Workspace selection screen
    And the user should see Workspaces assigned to the user
    When user clicks "Coffee U Story Company Ltd (Single)U" workspace
    Then user is redirected to the Dashboard screen
