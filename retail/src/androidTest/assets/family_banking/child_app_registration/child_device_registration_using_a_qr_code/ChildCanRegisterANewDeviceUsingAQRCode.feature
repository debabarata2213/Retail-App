Feature: Child App Registration

@mobile-android-manual @mobile-ios-manual @partially-automated @us @un
  Scenario: Child can register a new device using a QR code
    Given the following users are available
      """
      | Full Name                      | Username        | Passcode |
      | Identity Mobile Family         | idmob-family     | 00888 |
      | Identity Mobile Junior         | idmob-junior     | 00888 |
      """
    And parent user opens app
    And the app is registered with Passcode authenticator only after skipping biometrics
    """
     For instructions to register with Passcode
     please see feature "CreateAPasscode" or scenario "Create a passcode"
     """
    And parent user is logged in successfully
    And parent user is on the Dashboard screen
    And user navigates to Family option on the Accounts tab of the Dashboard
    And child user is previously onboarded but not registered
    And child user opens app
    And child user taps Set up as a child button on their device
    And QR code screen is displayed on Child's app with the Registration QR code
    And parent user selects child (junior user)
    And child's Accounts and Transactions screen is displayed with Transfer and Get child's app buttons
    And parent user taps Get Child's App button
    And Scan code screen is displayed on parent's app
    And parent user scans QR code on Child's app
    And Authorize with Passcode screen is displayed on Parent's app
    And parent user provides valid Passcode
    And child's Accounts and Transactions screen is displayed on Parent's app
    When child user sees Welcome screen on Child's app
    And child taps Continue
    And child user can set up Biometric and Passcode
    And Well done screen is displayed on the Child's app
    And child user can login with Biometric or Passcode