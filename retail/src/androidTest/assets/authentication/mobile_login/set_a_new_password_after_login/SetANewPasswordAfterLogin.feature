Feature: Mobile login

  Scenario: Set a new password after login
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
    And the app is registered with Passcode authenticator only after skipping biometrics
     """
     For instructions to register with Passcode
     please see feature "CreateAPasscode" or scenario "Create a passcode"
     """
    And user is logged in successfully
    And user is on the Dashboard screen
    And user clicks user avatar in the top left corner
    And user clicks "Profile and security" option
    And user confirms log out
    And Welcome back screen is displayed with user's name and option to log in with passcode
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
    And user clicks Passcode login
    And Passcode Login screen is displayed
    And user provides valid Passcode
    And Update your password screen is displayed
    When user enters new password in the "New password" field
    And user taps Confirm
    Then Success screen is displayed to say that password was successfully changed
    And user is on the Dashboard screen after tapping Done
