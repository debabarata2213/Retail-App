Feature: Approve contacts

 Background:
  Given the available environments are:
   | Environment | Prefix           | Default Password |
   | mb-stg      | ref-mb-stg-      | Pass1234         |
   | mb-stable   | ref-mb-stable-   | Pass1234         |
  And the following test user is available:
   | Full Name               | Username        | Passcode
   | Kristel Jewel (SEPA)    | ukristel    | 00888
  And Required to have a minimum 1 approval level
  And User entitled to create contact
  And User entitled to approve contact
  And new contact is already added with unique name
  And user navigates to the login screen
  And the login form is displayed with fields "Username" and "Password"
  When the user enters "ukristel" into the "Username" field
  And the user enters "Pass1234" into the "Password" field
  And the user clicks the "Log in" button
  Then Create passcode screen is displayed
  When the user enters "00888" into the "Passcode" field
  Then Confirm passcode screen is displayed
  When the user enters "00888" into the "Passcode" field
  Then the user should be logged in successfully
  And the user is redirected to the "Dashboard" page

  Scenario Approve new contact
   Given the user clicks the "Move Money" button
   Then the user is redirected to the "Move Money" hub
   When the user clicks the "Contacts" tab
   Then the user is redirected to the "Contacts" list
   And User clicks awaiting approval banner
   Then Contacts Pending approvals screen is displayed
   When User select the contact mentioned in background
   Then Contact details screen is displayed
   And Approve and Reject buttons are displayed
   When user taps Approve button
   Then Approval comment screen with comment field is displayed
   When user types comment in comment field
   And tap Approve button
   Then Contact approval confirmation screen with Done button is displayed
   When user taps Done button
   Then Contacts Pending approvals screen is displayed
   And Contact is no longer in the list

  Scenario Reject edit request of an existing contact
   Given the user clicks the "Move Money" button
   Then the user is redirected to the "Move Money" hub
   When the user clicks the "Contacts" tab
   Then the user is redirected to the "Contacts" list
   And User clicks awaiting approval banner
   Then Contacts Pending approvals screen is displayed
   When User selects contact with updated data
   Then Contact details screen is displayed
   And Approve and Reject buttons are displayed
   And user taps Reject button
   Then Rejection comment screen with comment field is displayed
   When user types comment in comment field
   And tap Reject button
   Then Contact rejection confirmation screen with Done button is displayed
   When user taps Done button
   Then Contacts Pending approvals screen is displayed
   And Contact is no longer in the list
