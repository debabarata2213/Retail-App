Feature: Device registration (Mobile enrollment)

  @mobile-android-manual @mobile-ios-manual
  Scenario: Set up biometrics
    Given the following users are available
      """
      Manual test user:
      | Full Name                      | Username        | Passcode  |
      | Identity Mobile Manual         | idmob-manual    | 00888     |
      """
    And User opens app
    And user has not registered to use the app previously
    And Device is set up to use fingerprint or faceID biometrics
    And user selects "Set up your app" option on Self Enrollment screen
    And user enters valid username and password on Let's get started screen
    And user taps Log in
    And Enable biometrics screen is displayed with options to enable biometrics or set it up later
     """
     Enable Biometric options will differ between Android and iOS depending on supported biometric
     Android - Enable biometrics
     iOS - Enable Touch ID / Enable Face ID 
     """
    When user selects the option to enable biometric
    And sets up valid biometrics
    Then user is prompted to set up passcode
    And Create passcode screen is displayed

