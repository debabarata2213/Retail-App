Feature: Device registration (Mobile enrollment)

  Scenario: Set a new password after device registration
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
    And user is configured to Change password during Login via Employee App
     """
     Log in to Employee web application with bank admin user credentials
     e.g. ref-mb-stable-fisa01 and Pass1234
     Search for user via username
     e.g. ref-mb-stable-idmob-manual
     Select user in results list and click "Open Profile" button
     Navigate to Login & security > Actions on next login section
     Enable "Change password" and Save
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
    And Update your password screen is displayed
    When user enters new password in the "New password" field
    And user taps Confirm
    Then Success screen is displayed to say that password was successfully changed
    And Well done screen is displayed
