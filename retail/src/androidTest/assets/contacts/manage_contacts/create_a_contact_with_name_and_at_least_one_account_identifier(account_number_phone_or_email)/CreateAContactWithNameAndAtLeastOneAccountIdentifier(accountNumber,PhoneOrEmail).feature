Feature: Manage Contacts

  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix           | Default Password |
      | mb-stg       | ref-mb-stg-      | Pass1234         |
      | mb-stable    | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name    | Username  |
      | Super Persona    | Paolo Doe    | paolo     |
    When the user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-paolo" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as cards tile, accounts tile, bottom and header navigation bars etc.

  Scenario: Create a contact with name and at least one account identifier (account number, phone or email)
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Pay & transfer" tab is displayed
    And "Manage contacts" entry point is displayed
    When the user clicks on the "Manage contacts" entry point
    Then the "Contacts" list is displayed
    And Add new contact button (+) is displayed
    When user clicks new contact button
    Then "Add a contact" screen is displayed
    And "Name" and "Account Number" fields are displayed
    And "Save" button is displayed
    When user fills in the "Name" field with name (e.g. "TestName")
    And user fills in the "Account Number" field with account number (e.g. "6357582753")
    And user clicks "Save" button
    Then the contact is created successfully
    And Contact details screen is displayed
    When user clicks back to contacts list screen
    And user clicks search icon
    Then the "Search" screen is displayed
    And search field is displayed
    When user fills in the search field with the name of the contact (e.g. "TestName")
    Then result list is displayed
    And result list contains contact created before
