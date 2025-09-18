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

  Scenario: End live chat conversation
    Given user clicks user avatar in the top left corner
    Then More menu screen is displayed with Communication section
    And Communication section contains "Live chat" option
    When the user taps on the "Live Chat" option
    Then the "Live Chat" screen should be displayed
    And the user should see "Type a message" field
    When the user enters text into "Type a message" field
    And clicks send button
    Then the message should be sent successfully
    And message is displayed in the chat window
    When user clicks "End chat" button
    Then End chat confirmation dialog with "Continue chat" and "End chat" options is displayed
    When user clicks "End chat" button
    Then the user should be redirected to the More menu screen
