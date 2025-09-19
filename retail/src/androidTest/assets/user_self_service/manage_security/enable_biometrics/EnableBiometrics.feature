Feature: Manage Security

  @mobile-android-manual @mobile-ios-manual
  Scenario: Enable biometrics
    Given the following users are available
      """
      Manual test user:
      | Full Name                      | Username        | Passcode  |
      | Identity Mobile Manual         | idmob-manual    | 00888     |
      """
    And User opens app
    And the app is previously registered with Passcode authenticator only after skipping biometrics
     """
     For instructions to register with Passcode
     please see feature "CreateAPasscode" or scenario "Create a passcode"
     """
    And user is logged in successfully
    And user is on the Dashboard screen
    And user clicks user avatar in the top left corner
    And user clicks "Profile and security" option
    And the Settings screen is displayed
    When user toggles the biometric option on the Security menu
    And user enables biometric (Fingerprint or Face ID)
    Then a success screen is be displayed for the user saying that biometric is successfully enabled
    And user can login with biometric after session ends

  @mobile-android-manual @mobile-ios-manual
  Scenario: Disable biometrics
    Given the following user is available
      """
      Manual test user:
      | Full Name                      | Username        | Passcode  |
      | Identity Mobile Manual         | idmob-manual    | 00888     |
      """
    And User opens app
    And the app is previously registered with with Biometric and Passcode authenticators
     """
     For instructions to register with Passcode
     please see feature "CreateAPasscode" or scenario "Create a passcode"
     """
    And user is logged in successfully
    And user is on the Dashboard screen
    And user clicks user avatar in the top left corner
    And user clicks "Profile and security" option
    And the Settings screen is displayed
    When user toggles the biometric option on the Security menu
    And user logs out
    Then option to log in with biometric is not available for the user
    And the user can log in with passcode