Feature: Reset a forgotten passcode

  @mobile-android-automated @mobile-ios-automated @us @un
  Scenario: Set a new Passcode after the identity verification via OTP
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
    And user clicks Passcode login
    And Passcode Login screen is displayed with Login with passcode and Forgot passcode? options
    And user taps Forgot passcode button
    And Your account details screen is displayed with username and password fields and Log in button
    And user provides valid username and password and taps Log in
    And Get a one-time password screen is displayed with mobile number and email options
    And user selects email channel to receive OTP and taps Continue button
    And Enter one-time password screen is displayed with OTP field, Resend my OTP button, Experiencing Problems? button and Submit button
    And user provides valid OTP from email and taps Submit
    When Create your passcode screen is displayed with option to set up passcode and Experiencing problems? button
    And user provides valid passcode
    And Confirm your passcode screen is displayed with option to confirm passcode and Experiencing problems? button
    And user confirms valid passcode
    Then Well Done! screen is displayed informing user that their passcode was changed successfully
    And user can tap Done button
    And Welcome back screen is displayed with user's name and option to log in with passcode 
