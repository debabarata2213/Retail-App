Feature: Contact List & Details

  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username        | Passcode
      | MWSSA01 Jones (SEPA)    | mwssa01-s       | 00888
    And new contact is already added with unique name
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "mwssa01-s" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log in" button
    Then Create passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then Confirm passcode screen is displayed
    When the user enters "00888" into the "Passcode" field
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" page

  Scenario: Search for a contact
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    When the user clicks the "Contacts" tab
    Then the user is redirected to the "Contacts" list
    When user taps on search bar
    And user types contact name mentioned in background
    Then Result list contains exactly one contact with name mentioned in background