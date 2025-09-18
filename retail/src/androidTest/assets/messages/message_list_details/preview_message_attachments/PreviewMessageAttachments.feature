Feature: Message List & Details

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix           | Default Password |
      | mb-stg       | ref-mb-stg-      | Pass1234         |
      | mb-stable    | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name    | Username  |
      | Super Persona    | Paolo Doe    | paolo     |
    And new message with attachment is sent
    """
    Test case for sending message:
    ../compose_message
    /compose_a_message_with_a_topic_a_subject_and_a_body
    /ComposeAMessageWithATopic,ASubject,AndABody.feature
    """
    When the user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-paolo" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen

  Scenario: Preview message attachments
    Given dashboard elements are displayed such as cards tile, accounts tile, bottom and header navigation bars etc.
    And Tab bar is displayed with Help tab
    When user clicks Help tab
    Then "Contact us" section is displayed
    And Messages option is displayed in this section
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
