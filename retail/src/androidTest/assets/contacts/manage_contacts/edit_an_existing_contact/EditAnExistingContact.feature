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
    And new contact is created with "TestContact" name
    """
    Test case for creating contact:
    ../manage_contacts
    /create_a_contact_with_name_and_at_least_one_account_identifier(account_number,_phone_or_email)
    /CreateAContactWithNameAndAtLeastOneAccountIdentifier(accountNumber,PhoneOrEmail).feature
    """
    When the user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-paolo" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as cards tile, accounts tile, bottom and header navigation bars etc.

  Scenario: Edit an existing contact
    Given the user clicks the "Move Money" button
    Then the user is redirected to the "Move Money" hub
    And "Pay & transfer" tab is displayed
    And "Manage contacts" entry point is displayed
    When the user clicks on the "Manage contacts" entry point
    Then the "Contacts" list is displayed
    And search icon is displayed
    When user clicks search icon
    Then Search screen is displayed
    When user fills search field with the name of the contact created in background ("TestContact")
    Then result list is displayed
    And result list contains contact created before
    When user clicks on the contact in the result list
    Then Contact details screen is displayed
    And Edit icon is displayed
    When user clicks on the Edit icon
    Then Edit contact screen is displayed
    And "Name" and "Account Number" fields are displayed
    And "Save" button is displayed
    When user updates values in the "Name" fields ("TestContact" to "TestContactUpdated")
    And user clicks "Save" button
    Then the contact is updated successfully
    And user is redirected to the "Contact details" screen
    When user clicks back to contacts list screen
    And user clicks search icon
    Then the "Search" screen is displayed
    And search field is displayed
    When user fills search field with the updated name of the contact ("TestContactUpdated")
    Then result list is displayed
    And result list contains contact with updated name ("TestContactUpdated")
