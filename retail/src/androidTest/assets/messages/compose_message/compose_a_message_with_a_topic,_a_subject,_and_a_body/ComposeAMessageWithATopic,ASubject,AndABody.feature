Feature: Compose Message

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix           | Default Password |
      | mb-stg       | ref-mb-stg-      | Pass1234         |
      | mb-stable    | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name    | Username  |
      | Super Persona    | Paolo Doe    | paolo     |
    When the user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-paolo" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen

  Scenario: Compose a message with a topic, a subject, and a body
    Given dashboard elements are displayed such as cards tile, accounts tile, bottom and header navigation bars etc.
    And Tab bar is displayed with Help tab
    When user clicks Help tab
    Then "Contact us" section is displayed
    And Messages option is displayed in this section
    When user clicks Messages option
    Then Messages screen is displayed
    And Screen contains tabs: Inbox, Sent, Drafts
    And "+" button is displayed in the right top corner
    When user clicks "+" button
    Then "New message" screen is displayed
    And Topic, Subject and Message fields are displayed
    And attachments and send icons are displayed
    When user clicks on Topic field
    Then Topic picker is displayed with values: Dispute Topic and Inquire Topic
    When user chooses Dispute Topic
    Then Topic field is filled
    When User fills Subject with random value (e.g. TestSubject)
    And User fills message with random value (e.g. TestMessage)
    And user clicks on send icon
    Then user lands on Messages screen
    When user clicks Sent tab
    Then just sent message should be displayed
