Feature: Compose Message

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

  Scenario: Attach files and remove attachments before sending
    Given user clicks user avatar in the top left corner
    Then More menu screen is displayed with Communication section
    And Communication section contains Messages option
    When user clicks Messages option
    Then Messages screen is displayed
    And Screen contains tabs: Inbox, Sent, Drafts
    And "+" button is displayed in the right top corner
    When user clicks "+" button
    Then "New message" screen is displayed
    And Topic, Subject and Message fields are displayed
    And attachments and send icons are displayed
    When user clicks attachments icon
    Then attachments options dialog is displayed with "Select file", "Select picture" and "Take picture" options
    When user clicks "Select file" option
    Then file picker is displayed
    When user selects file from the file picker
    Then selected file is attached to the message
    And file name is displayed in the attachments field with delete icon
    When user clicks delete icon
    Then file is removed from the attachments field