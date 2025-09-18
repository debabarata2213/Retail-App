Feature: Manage Contacts

  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username        | Passcode
      | MWSSA01 Jones (SEPA)    | mwssa01-s       | 00888
    And User required to have 0 approval level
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

  Scenario: Create a contact with one or multiple accounts
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    When the user clicks the "Contacts" tab
    Then the user is redirected to the "Contacts" list
    When taps + (plus) icon at the contact list header
    And Inputs name field
    And inputs contact address
    And inputs account name
    And inputs valid IBAN for Netherlands (bank name and bank adress are prefilled)
    When selects account type
    And inputs account holder address
    And taps Submit button
    Then success result screen is displayed
    When taps Done button
    And new contact has been added to contact list
