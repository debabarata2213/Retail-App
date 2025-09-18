Feature: Manage Payments

  @mobile-android-automation @mobile-ios-automation @us @un
  Background:
    Given the available environments are:
      | Environment | Prefix           | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234         |
      | mb-stable   | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Full Name               | Username        | Passcode
      | Kristel Jewel (SEPA)    | ukristel    | 00888
    And payment with Entered status is already added
    # new payment can be created with mobile app
    # in automation, payment is created before test execution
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

  Scenario: View payment summary while approving or rejecting multiple payments
    Given User taps on Approvals tab on Home hub
    Then Manage approvals screen is displayed
    When user taps Transfers
    Then A List of the approval will appear in the screen
    When User Click on the "Choose" button
    Then Checkbox appear beside each item in the approvals list
    When User can mark the check boxes to select multiple payment to take action for them
    Then Two sticky buttons appears at the bottom of the screen "p1" And "p2" buttons (p1 = "Approve", p2 = "Reject")
    When User click on "p1" button (p1 = "Approve")
    Then the user will be navigated to the Summary screen which will contain all the selected payments
    And The summary screen will have the payments grouped by their type either StAnding or Recurring payments
    And By default the group will be collapsed And show only the total amount of the payments
    When the user press on Show All, to view the payments
    Then the group will expAnd And each payment in the group should be shown
    And The other group should remain collapsed
    When the user click "p1" button (p1 = "Approve All")
    Then Comments screen is displayed
    When user clicks "Approve" button
    Then the user will be navigated to Result screen
    When user clicks "Done" button in the result screen
    Then User will be navigated to the Approval list screen again
