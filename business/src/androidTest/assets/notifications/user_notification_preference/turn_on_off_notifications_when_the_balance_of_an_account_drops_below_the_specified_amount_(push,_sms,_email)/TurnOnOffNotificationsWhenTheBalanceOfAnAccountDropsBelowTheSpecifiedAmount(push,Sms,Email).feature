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

  Scenario: Turn on/off notifications when the balance of an account drops below the specified amount (push, sms, email)
    Given Notification bell icon is displayed in the top right corner
    When the user clicks the notification bell icon
    Then "Notifications" screen is displayed
    And the user can see the list of notifications
    And user can see "Manage notifications" button (settings icon)
    When user clicks "Manage notifications" button
    Then "Manage notifications" screen is displayed
    And user can see notification preferences icon (settings icon) in the top right corner
    When the user clicks the notification preferences icon
    Then "Manage notifications" screen is displayed
    And "Approval updates" and "Account balance and transactions" sections are displayed
    When the user clicks first account in "Account balance and transactions" section
    Then Notifications details screen for first account is displayed
    And "Balance" and "Debits and credits" options are displayed
    When user clicks "Balance" option
    Then "Balance" screen is displayed
    And "Allow notifications" toggle is displayed
    When user clicks "Allow notifications" toggle
    Then "Balance" and "Channels" sections are displayed
    And "Channels" section contains "Push", "SMS", and "Email" options
    And Push channel is enabled by default
    When user clicks Balance field
    Then "Balance" screen with "Save amount" button is displayed
    When user enters amount into the "Balance" field (e.g. 100)
    And user clicks "Save amount" button
    Then "Balance" screen is displayed with the specified amount
    When user clicks sms toggle
    Then "SMS" channel is enabled
    And Channels section is displayed with the updated settings
    When user clicks back button
    Then Notifications details screen for first account is displayed
    And "Push", "SMS" channels are shown in Balance section
