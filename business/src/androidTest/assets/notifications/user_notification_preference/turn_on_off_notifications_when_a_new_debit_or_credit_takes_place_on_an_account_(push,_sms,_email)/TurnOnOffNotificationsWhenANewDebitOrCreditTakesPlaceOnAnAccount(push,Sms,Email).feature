Feature: User Notification Preference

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
    And the user clicks the "Log in" button
    Then Create passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then Confirm passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" page

  Scenario: Turn on/off notifications when a new debit or credit takes place on an account (push, sms, email)
    Given Notification bell icon is displayed in the top right corner
    When the user clicks the notification bell icon
    Then "Notifications" screen is displayed
    And the user can see the list of notifications
    And user can see "Manage notifications" button (settings icon)
    When user clicks "Manage notifications" button
    Then "Manage notifications" screen is displayed
    And "Approval updates" and "Account balance and transactions" sections are displayed
    When the user clicks first account in "Account balance and transactions" section
    Then Notifications details screen for first account is displayed
    And "Balance" and "Debits and credits" options are displayed
    When user clicks "Debits and credits" option
    Then "Debits and credits" screen is displayed
    And "Allow notifications" toggle is displayed
    When user clicks "Allow notifications" toggle
    Then Channels section is displayed
    And "Push" toggle is enabled by default
    When user clicks back button
    Then Notifications details screen for first account is displayed
    And "Push" channel is shown in Debits and credits section
