Feature: Message List & Details

  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username        | Passcode  |
      | Kristel Jewel (SEPA)    | ukristel        | 00888     |
    And new message with attachment is sent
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

  Scenario: Preview the message attachments
    Given user clicks user avatar in the top left corner
    Then More menu screen is displayed with Communication section
    And Communication section contains Messages option
    When user clicks Messages option
    Then Messages screen is displayed
    And Screen contains tabs: Inbox, Sent, Drafts
    When user clicks Sent tab
    Then sent messages list is displayed
    And at least one message is in the list (message with attachment sent in background)
    When user opens this message
    Then Message details screen is displayed
    And the message contains attachments
    When user clicks on the attachment
    Then Attachment preview screen is displayed
    And close icon is displayed
    When user clicks close icon
    Then message details screen is displayed