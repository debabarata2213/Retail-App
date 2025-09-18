Feature: Live chat

  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username        | Passcode  |
      | Kristel Jewel (SEPA)    | ukristel        | 00888     |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ukristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Sign In" button
    Then Create passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then Confirm passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" page

  Scenario: Select a topic from a list of topics
    Given user clicks user avatar in the top left corner
    Then More menu screen is displayed with Communication section
    And Communication section contains "Live chat" option
    When the user taps on the "Live Chat" option
    Then the "Live Chat" screen should be displayed
    And the user should see "Type a message" field and list of predefined topics (such as General, Cards, Mortgages, etc.)
    When user taps one of the predefined topic e.g. "General" topic
    Then the predefined topic message is shown in the chat window (e.g. "General" topic message)