Feature: Account Overview & Details

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona                          | Full Name               | Username        |
      | Super Persona                    | Kristelcfo              | kristel      |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as accounts tile, latest transactions tile, bottom and header navigation bars etc.

  Scenario: Copy and share account details
    When the user taps on the "Accounts" tab in the bottom navigation bar
    Then the user should be navigated to the "My Accounts" screen

    When the user taps on the first "current account" from the list e.g "Current Account .."
    Then the user should be navigated to the "Transactions" screen

    When the user taps on the "Account Details" button
    Then the user should be presented with the Account Details screen

    When the user taps on the "Share" button
    Then the user should see a bottom sheet with the following account details:
      | Account Holder Name  | accountName           |
      | Account Number       | accountNumber         |
      | BIC                  | bic                   |
      | Borrower             | borrower              |

    And the "Account Holder" section in the bottom sheet should contain the value of Account Name if it is not empty
    And the "Account Number" section in the bottom sheet should contain the value of Account Number if it is not empty
    And the "BIC" section in the bottom sheet should contain the value of bic if it is not empty
    And the "Borrower" section in the bottom sheet should contain the value of borrower if it is not empty

    When the user taps on the Share button in account details screen
    Then PDF document will be generated and displayed on the screen
    And the user verifies that the account details are correct and visible in the generated document