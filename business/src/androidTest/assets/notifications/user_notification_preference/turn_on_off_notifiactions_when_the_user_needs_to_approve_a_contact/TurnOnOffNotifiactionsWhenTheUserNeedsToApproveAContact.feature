Feature: User Notification Preference

  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username        | Passcode  |
      | Kristel Jewel (SEPA)    | ukristel        | 00888     |
    And notification preferences toggle for Contacts in "Awaiting your action" section is set to "On"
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
    And the user is redirected to the "Dashboard" page

  Scenario: Turn on/off notifications when the user needs to approve a contact
    Given Notification bell icon is displayed in the top right corner
    When the user clicks the notification bell icon
    Then "Notifications" screen is displayed
    And the user can see the list of notifications
    And user can see "Manage notifications" button (settings icon)
    When user clicks "Manage notifications" button
    Then "Manage notifications" screen is displayed
    And "Approval updates" and "Account balance and transactions" sections are displayed
    And "Approval updates" section has "Awaiting your action" and "Requests you made" options
    When user clicks "Awaiting your action" option
    Then "Awaiting your action" screen is displayed
    And "Batches", "Payments" and "Contacts" toggles are displayed
    When user swipe left "Contacts" toggle
    Then confirmation alert is displayed with "Turn off" button
    When user clicks "Turn off" button
    Then "Contacts" toggle is disabled
    When user clicks back button
    Then "Manage notifications" screen is displayed
    When user clicks "Awaiting your action" option
    Then "Awaiting your action" screen is displayed
    And "Contacts" toggle is disabled
    When user clicks "Contacts" toggle
    Then "Contacts" toggle is enabled
    When user clicks back button
    Then "Manage notifications" screen is displayed
    When user clicks "Awaiting your action" option
    Then "Awaiting your action" screen is displayed
    And "Contacts" toggle is enabled
