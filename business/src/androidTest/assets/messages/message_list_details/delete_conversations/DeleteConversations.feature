Feature: Message List & Details

  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username        | Passcode
      | Kristel Jewel (SEPA)    | ukristel    | 00888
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

  Scenario: Delete conversations
    Given user clicks user avatar in the top left corner
    Then More menu screen is displayed with Communication section
    And Communication section contains Messages option
    When user clicks Messages option
    Then Messages screen is displayed
    And Screen contains tabs: Inbox, Sent, Drafts
    When user clicks Sent tab
    Then sent messages list is displayed
    And at least one message is in the list (message sent in background)
    When user clicks on the message
    Then Message details screen is displayed
    And delete icon is displayed on the top right corner
    When user clicks delete icon
    Then confirmation dialog is displayed
    When user clicks "Delete" button (on the dialog)
    Then message is deleted
    And user is redirected to Sent messages screen
    And deleted message is not visible
