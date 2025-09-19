Feature: Message List & Details

  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username        | Passcode  |
      | Kristel Jewel (SEPA)    | ukristel        | 00888     |
    And new message is sent
    """
    Test case for sending message:
    ../compose_message
    /compose_a_message_with_a_topic_a_subject_and_a_body
    /ComposeAMessageWithATopic,ASubject,AndABody.feature
    """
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

  Scenario: Mark conversations as read and not read
    Given user clicks user avatar in the top left corner
    Then More menu screen is displayed with Communication section
    And Communication section contains Messages option
    When user clicks Messages option
    Then Messages screen is displayed
    And Screen contains tabs: Inbox, Sent, Drafts
    When user clicks Sent tab
    Then sent messages list is displayed
    And at least one message is in the list (message sent in background)
    When user long clicks on this message (holds for 2 seconds)
    Then the message is selected
    And Mark as unread icon is displayed
    When user clicks Mark as unread icon
    Then the message is marked as unread
    When user long clicks on this message (holds for 2 seconds)
    Then the message is selected
    And Mark as read icon is displayed
    When user clicks Mark as read icon
    Then the message is marked as read