Feature: Live Chat

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix           | Default Password |
      | mb-stg       | ref-mb-stg-      | Pass1234         |
      | mb-stable    | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Persona    | Full Name             | Username  |
      | US Persona | Android US Automation | and-us    |
    When the user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-paolo" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as cards tile, accounts tile, bottom and header navigation bars etc.

  Scenario: Close chat
    Given Help tab is displayed in tab layout
    When the user taps on the "Help" tab
    Then the "Help" screen should be displayed
    And Help screen contains Live Chat option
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
    Then the user should be redirected to the "Help" screen
