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
    When user clicks "Coffee U Story Company Ltd (Single)U" workspace
    Then user is redirected to the Dashboard screen
    And user clicks user avatar in the top left corner
    And user clicks "Log out" button
    When user confirms log out
    Then the user should be logged out successfully

  Scenario: Brute force protection on passcode failure
    Given Welcome back screen is displayed
    And Passcode login button is displayed
    When user clicks on Passcode login button
    Then Passcode login screen is displayed
    When the user enters invalid passcode e.g. "12345" into the "Passcode" field
    Then Alert with "Incorrect passcode" title and OK button is displayed
    When user clicks OK
    And user repeats the invalid passcode step 2 more times
    Then error "Your account has been locked" with OK button is displayed
    And user is temporary blocked

    """
    To unlock the user:
    open https://employee.<Environment>.reference.azure.backbaseservices.com
    e.g. https://employee.mb-stable.reference.azure.backbaseservices.com
    login with <Prefix>+fisa01 and <Default Password>
    e.g. ref-mb-stable-fisa01 and Pass1234
    type <Prefix>+<Username> in Username field and click Find user
    e.g. ref-mb-stable-ukristel
    Click user in results list and click "Open Profile" button
    Click unlock user, provide a reason and click unlock
    """

