Feature: Manual Fallback

Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg       | ref-mb-stg-     | Pass1234         |
      | mb-stable    | ref-mb-stable-  | Pass1234         |
       And the following test user is available:
      | Username    | Persona       | Full Name  |
      | paolo       | Super Persona |  Paolo Doe |
    And the login screen is displayed with fields "Username" and "Password"
    And the user tap on "Set up your app" button
    When the user enters "paolo" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user taps the "Log in" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    When the user taps on "Accounts" in the bottom navigation
    And the Accounts screen is displayed
    Then the user should swipe down to see the options:
      | Option                  |
      | Edit Accounts           |
      | Manage Direct Deposit   |
      | Link External Accounts  |

@mobile-android-manual @us
Scenario: Instructions for manual switch when employer or payroll provider isn't searchable.
    When the user swipe down and tap on "Manage Direct Deposit" button
    Then the user should see the "Manage Direct Deposit" screen
    And "Edit Direct Deposit" button is displayed
    And the user taps on the "Edit Direct Deposit" button
    Then the Atomic (third party sdk) webview should be opened as model with "Welcome back" screen

    When the user taps on the "Set up another direct deposit" button
    And the accounts list is displayed
    And the user tap on any account from the accounts list
    And the user enters invalid search phrase "." to see no results in the payroll provider search bar
    Then the user should see the "Find your payroll provider" button

    And the user taps on the "Find your payroll provider" button
    Then the user should see the "Search payroll providers" list
    And the user enters an invalid payroll provider (e.g., "invalid") in the search bar
    Then the user should see the "Setup manually" button
    And the user taps on the "Setup manually" button
    Then the user should see a "Set up manually" screen with the "Go to Accounts" button
    And the user taps on the "Go to Accounts" button
    Then the user should see the "Accounts" landing screen

@mobile-android-automated @us
Scenario: Instructions for manual switch when user prefers it
    When the user swipe down and tap on "Manage Direct Deposit" button
    Then the user should see the "Setup Direct Deposit" incentive screen
    And the user taps on the "Setup Direct Deposit" button
    Then the user should be in "Direct Deposit" screen
    And the user should see the "Prefer to set up manually" card
    When the user taps on the "Prefer to set up manually" button
    Then the user should see a "Set up manually" screen with the "Go to Accounts" button
    And the user taps on the "Go to Accounts" button
    Then the user should see the "Accounts" landing screen
