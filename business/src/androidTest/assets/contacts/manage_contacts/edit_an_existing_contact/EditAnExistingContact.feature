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

  Scenario: Edit an existing contact
   Given the user clicks the "Move Money" button
   Then the user is redirected to the "Move Money" hub
   When the user clicks the "Contacts" tab
   Then the user is redirected to the "Contacts" list
   When Tap one of the contact from list
   And Tap Edit contact info button
   And modify name, account number and bic number
   And tap Submit button
   Then confirmation screen with done button is displayed
   When user taps done button
   Then user is redirected to contact details page
   And contact name, account number and bic are modified (updated)
