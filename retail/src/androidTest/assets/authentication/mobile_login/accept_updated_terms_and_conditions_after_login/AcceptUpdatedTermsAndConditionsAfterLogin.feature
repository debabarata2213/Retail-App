Feature: Mobile login

  Scenario: Accept updated terms and conditions after login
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
    And user clicks Passcode login
    And Passcode Login screen is displayed
    And user provides valid Passcode
    And Terms & Conditions screen is displayed with a checkbox to accept
    When user selects checkbox to confirm they have read and accept the new terms and conditions
    And user taps Done
    Then user is on the Dashboard screen
