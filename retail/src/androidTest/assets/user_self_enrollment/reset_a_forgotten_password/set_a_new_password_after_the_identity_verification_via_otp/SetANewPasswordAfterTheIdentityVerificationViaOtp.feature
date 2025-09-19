Feature: Reset a forgotten password

  @mobile-android-automated @mobile-ios-automated @us @un
  Scenario: Set a new Password after the identity verification via OTP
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
    And user has not registered to use the app previously
    And Self Enrollment screen is displayed with options to Set up your app, Get a username and password and Apply for an account
    And user selects "Set up your app" option
    And Let's get started screen is displayed with Username and Password fields to log in and Forgot credentials? button
    When user taps Forgot credentials? button
    And Forgot credentials? screen is displayed with I've forgotten my username and I've forgotten my password options
    And user taps I've forgotten my password option
    And Forgot your password? screen is displayed with username field
    And user provides valid username and taps Continue
    And Get a one-time password screen is displayed with mobile number and email options
    And user selects email channel to receive OTP and taps Continue button
    And Enter one-time password screen is displayed with OTP field, Resend my OTP button, Experiencing Problems? button and Submit button
    And user provides valid OTP from email and taps Submit
    And Update your password screen is displayed with New password field
    And user provides valid password and taps Confirm
    Then Success screen is displayed informing user that their password was changed successfully
    And user can tap Done button
    And Let's get started screen is displayed with Username and Password fields to log in
