Feature: Manage Direct Deposit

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
Scenario: User updates direct deposit account and allocation for an existing ADP provider
    When the user taps on the "Manage Direct Deposit" button
    Then the user should see the "Manage Direct Deposit" screen
    And "Edit Direct Deposit" button is displayed
    And the user taps on the "Edit Direct Deposit" button
    Then the Atomic (third party sdk) webview should be opened as model with "Welcome back" screen

    When the user selects "Update deposit amount" button in any existing "ADP" provider list
    And the accounts list is displayed
    And the user taps on any account from the accounts list

    And the user enters "test-good" in the User ID field and taps on "Continue"
    And the user enters "John" in the First Name field and taps on "Continue"
    And the user enters "Son" in the Last Name field and taps on "Continue"
    And the user selects the "Email" option and taps on "Continue"
    And the user enters a valid email (e.g., test@gmail.com) and taps on "Continue"

    Then the user should be on the "Confirm Paycheck Distribution" screen

    When the user taps on the "Change Distribution" button
    And the user selects the "Percentage" option and enters "50%" and taps on "Continue"
    Then the payroll distribution percentage should be updated to "50%"

    When the user taps on the "Change Distribution" button
    And the user selects the "Specific Amount" option and enters "$75" and taps on "Continue"
    Then the payroll distribution amount should be updated to "$75"

    And the user taps on the "Confirm" button
    Then the user should see the message "Your direct deposit has been updated successfully"

    When the user taps on the "Return to Backbase" button
    Then the Atomic (third party sdk) model should be dismissed
    And the user should see the "Manage Direct Deposit" screen

    When the user taps on the "Edit Direct Deposit" button again
    Then the Atomic (third party sdk) webview should be opened as model with "Welcome back" screen
    And the "Accounts" and "Paycheck" sections should reflect the updated details for the existing "ADP" provider:
      | Distribution Type | Amount |
      | Specific Amount   | $75    |

    When the user taps on the "Home" button in the bottom navigation
    Then the user should see the "Dashboard" screen
    And the user taps on the "Notification" icon in the top-right
    Then the user should receive the "Direct deposit switch updated" notification

@mobile-android-manual @us
Scenario: User updates direct deposit account with new employer or payroll provider
    When the user taps on the "Manage Direct Deposit" button
    Then the user should see the "Manage Direct Deposit" screen
    And "Edit Direct Deposit" button is displayed
    And the user taps on the "Edit Direct Deposit" button
    Then the Atomic (third party sdk) webview should be opened as model with "Welcome back" screen

    When the user taps on the "Set up another direct deposit" button
    And the accounts list is displayed
    And the user tap on any account from the accounts list
    And the user taps on the "Paycom" payroll provider

    And the user enters "test-good" in the User Name field and taps on "Continue"
    And the user enters "Pass1234" in the Password field and taps on "Continue"
    And the user enters "1234" in the SSN field and taps on "Continue"

    Then the user should be on the "Confirm Paycheck Distribution" screen
    And the user taps on the "Confirm" button
    Then the user should see the message "Your direct deposit has been updated successfully"

    When the user taps on the "Return to Backbase" button
    Then the Atomic (third party sdk) model should be dismissed
    And the user should see the "Manage Direct Deposit" screen

    When the user taps on the "Edit Direct Deposit" button again
    Then the Atomic (third party sdk) webview should be opened as model with "Welcome back" screen
    And the "Paycom" employee or payroll provider should be added
