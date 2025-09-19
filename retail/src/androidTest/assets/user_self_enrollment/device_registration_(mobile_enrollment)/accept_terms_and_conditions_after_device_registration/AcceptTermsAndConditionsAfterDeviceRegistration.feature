Feature: Device registration (Mobile enrollment)

  Scenario: Accept terms and conditions after device registration
    Given the following users are available
      """
      Manual test user:
      | Full Name                      | Username        | Passcode  |
      | Identity Mobile Manual         | idmob-manual    | 00888     |

      Auto test users:
      | Full Name                      | Username        | Passcode  |
      | Android Identity Automation    | and-id-auto     | 00888     |
      | iOS Identity Automation        | ios-id-auto     | 00888     |

      """
    And User opens app
    And user is configured to accept Terms and Conditions during Login via Employee App
     """
     Log in to Employee web application with bank admin user credentials
     e.g. ref-mb-stable-fisa01 and Pass1234
     Search for user via username
     e.g. ref-mb-stable-idmob-manual
     Select user in results list and click "Open Profile" button
     Navigate to Login & security > Actions on next login section
     Enable "Accept T&Cs" and Save
     """
    And user has not registered to use the app
    And Device is set up to use fingerprint or faceID biometrics
    And user selects "Set up your app" option on Self Enrollment screen
    And user enters valid username and password on Let's get started screen
    And user taps Log in
    And Enable biometrics screen is displayed with "Enable biometrics" and "Maybe later" options
    And user selects "Maybe later" option
    And Create passcode screen is displayed
    And user creates valid passcode
    And Confirm passcode screen is displayed
    And user confirms valid passcode
    And Terms & Conditions screen is displayed with a checkbox to accept
    When user selects checkbox to confirm they have read and accept the new terms and conditions
    And user taps Done
    Then Well done screen is displayed
