Feature: Manage spending limits

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix           | Default Password |
      | mb-stg       | ref-mb-stg-      | Pass1234         |
      | mb-stable    | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name     | Username  |
      | Super Persona    | Kristel       | kristel   |
    And the user has at least one Active card
    When the user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as cards tile, latest transactions tile, bottom and header navigation bars etc.

  Scenario: Set daily limits on withdrawals, online payments, and terminal purchases
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then the "Accounts" screen is opened
    When the user taps on the "Cards" tab in the top navigation bar
    Then the "Card details" screen is opened
    When the user switches to the Active card using cards carousel
    Then the "Spending limits" option is displayed on the "Card details" screen
    And contains a chart icon and the "Protect your card by setting limits on withdrawals and payments" description text
    When the user taps on the "Spending limits" option on the "Card details" screen
    Then the "Spending limits" screen is opened
    And contains a subtitle with the "Which limit do you want to change?" text
    And contains the "ATM withdrawals" option with the "Limits for cash withdrawals" description text and ATM icon
    And contains the "Online payments" option with the "Limits for online payments" description text and laptop icon
    When the user taps on the "ATM withdrawals" option on the "Spending limits" screen
    Then the "ATM withdrawals" screen is opened
    And contains a "Daily limit" option with the current limit value (e.g. "$5,000"), a maximum allowed value and a pen icon
    When the user taps on "Daily limit" option on the "ATM withdrawals" screen
    Then the "Update ATM withdrawals daily limit" screen is opened
    And contains the "Daily limit" input field with the current limit value (e.g. "$5,000")
    And contains information text under the "Daily limit" input field with a value of maximum allowed daily limit (e.g. "$10,000")
    And contains the "Update" button
    When the user updates value in the "Daily limit" input field to "$5,005"
    And the user taps on "Update" button
    Then the "ATM withdrawals" screen is opened
    And the current limit value is updated in the "Daily limit" option to "$5,005"