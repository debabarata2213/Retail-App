Feature: Mobile login

  @mobile-android-manual @mobile-ios-manual
  Scenario: Log in with biometrics (Fingerprint or Face ID)
    Given the following users are available
      """
      Manual test user:
      | Full Name                      | Username        | Passcode  |
      | Identity Mobile Manual         | idmob-manual    | 00888     |
      """
    And User opens app
    And the app is previously registered with Biometric and Passcode authenticators
     """
     For instructions to register with Biometric and Passcode, 
     please see feature "CreateAPasscode" or scenario "Create a passcode"
     """
    And Device is set up to use fingerprint or faceID biometrics
    And user is logged in successfully
    And user is on the Dashboard screen
    And user clicks user avatar in the top left corner
    And user clicks "Log out" button
    And user confirms log out
    And Welcome back screen is displayed with user's name and options to select biometric or passcode to login
     """
     Biometric options will differ between Android and iOS depending on supported biometric
     Android - Log in with biometrics
     iOS - Log in with Touch ID / Log in with Face ID 
     """
    When user selects biometrics option
    And user provides valid fingerprint or faceID biometric 
    Then user should be logged in successfully
    And user is redirected to the "Dashboard" page 
