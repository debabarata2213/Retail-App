Feature: Set up Direct Deposit
#  This feature is highly data-dependent.
#  Please don't complete the Direct deposit swith transaction by tapping "Confirm" button in "Confirm Paycheck Distribution" screen in Atomic webview flow (line.no: 96), the user will be blocked for further testing.
#  Atomic Third party SDK is being used for setting up Direct deposit switch, there is no API to cleanup the data and we don't have any control on it. So don't use the automation users for manual testing.

Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg       | ref-mb-stg-     | Pass1234         |
      | mb-stable    | ref-mb-stable-  | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name   | Username        |
      | Super Persona    | Sara Jones  | sara            |
    And the login screen is displayed with fields "Username" and "Password"
    And the user tap on "Set up your app" button
    When the user enters "sara" into the "Username" field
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

@mobile-android-automated @us
Scenario: Validate the Setup Direct Deposit screen - Direct Deposit - Begin Setup
    When the user swipe down and tap on "Manage Direct Deposit" button
    Then the user should see the "Setup Direct Deposit" incentive screen
    And the user taps on the "Setup Direct Deposit" button
    Then the user should see the "Direct Deposit" screen
    And the user should be able to see the "Begin Setup" button

@mobile-android-automated @us
Scenario: Validate the Setup Direct Deposit screen - Direct Deposit - Compliance screen
    When the user swipe down and tap on "Manage Direct Deposit" button
    Then the user should see the "Setup Direct Deposit" incentive screen
    And the user taps on the "Setup Direct Deposit" button
    Then the user should be in "Direct Deposit" screen
    And the user should be able to see the "Learn what data is shared and how it's protected" link
    When the user taps on the "Learn what data is shared and how it's protected" link
    Then the user should see the "How Your Data Is Managed" screen
    When the user taps on the "Close" button in the Compliance screen
    Then the user should be redirected back to the "Direct Deposit" screen

@mobile-android-automated @us
Scenario: Validate the Setup Direct Deposit screen - Direct Deposit - About screen
    When the user swipe down and tap on "Manage Direct Deposit" button
    Then the user should see the "Setup Direct Deposit" incentive screen
    And the user taps on the "Setup Direct Deposit" button
    Then the user should be in "Direct Deposit" screen
    And the user should see the "About Direct Deposit" option
    When the user taps on the "About Direct Deposit" card
    Then the user should see the "About Direct Deposit" screen
    And verify the user is on the "About Direct Deposit" screen
    When the user taps on the "close" button in the "About Direct Deposit" screen
    Then the user should be redirected back to the "Direct Deposit" screen

@mobile-android-manual @us
Scenario: Find employer payroll provider & switch full/partial direct deposits to your account(s) of choice.
    When the user swipe down and tap on "Manage Direct Deposit" button
    Then the user should see the "Setup Direct Deposit" incentive screen
    And the user taps on the "Setup Direct Deposit" button
    Then the user should be on the "Direct Deposit" screen
    And verify the user is able to see the "Begin Setup" button
    And the user taps on the "Begin Setup" button
    Then the Atomic (third party sdk) webview model should be loaded
    And the landing screen should be displayed with "Update your direct deposit to Backbase" option
    And the user taps on the "Continue" button in the Atomic (third party sdk) model landing screen

    When the user is on the "Which account would you like to deposit your paycheck into?" screen
    Then the user taps on any account from the Account list
    And the employer payroll provider list is displayed
    And the user taps on the "ADP" payroll provider

    And the user enters "test-good" in the User ID field and taps on "Continue"
    And the user enters "John" in the First Name field and taps on "Continue"
    And the user enters "Son" in the Last Name field and taps on "Continue"
    And the user taps on the "Phone" option and taps on "Continue"
    And the user enters a 10-digit phone number (e.g., 999-999-9999) and taps on "Continue"

    Then the user should be on the "Confirm Paycheck Distribution" screen

    When the user taps on the "Change Distribution" button
    And the user selects the "Percentage" option and enters "50%" and taps on "Continue"
    Then the payroll distribution percentage is updated to "50%"

    When the user taps on the "Change Distribution" button
    And the user selects the "Specific Amount" option and enters "$75" and taps on "Continue"
    Then the payroll distribution amount is updated to "$75"

    When the user taps on the "Change Distribution" button
    And the user selects the "Entire Paycheck" option
    Then the entire paycheck will be deposited to the selected account

    And the user taps on the "X" close button
    Then the user should see a popup dialog with the options:
      | Return to Backbase |
      | Close              |
    And the user taps on the "Return to Backbase" button
    Then the user is redirected to the "Direct Deposit" screen
