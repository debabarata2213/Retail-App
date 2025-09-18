Feature: Web login

  @mobile-android-manual @mobile-ios-manual @us @un
  Scenario: Approve web login with passcode on mobile device
    Given the following users are available
      """
      Automated test users:
      | Full Name                      | Username        | Passcode |
      | Android Identity Automation    | and-id-auto     | 00888 |
      | iOS Identity Automation        | ios-id-auto     | 00888 |

      Manual test user:
      | Full Name                      | Username        | Passcode  |
      | Identity Mobile Manual         | idmob-manual    | 00888     |
      """
    And 2FA role is configured for the user
    """
    On Admin Console, 2FA role is enabled under
    Users > Select User > Role mapping > Assign role > Filter by realm roles
    Select 2FA role and assign to user
    """
    And User opens app
    And the app is registered with Passcode authenticator only after skipping biometrics
      """
      For instructions to register with Passcode
      please see feature "CreateAPasscode" or scenario "Create a passcode"
      """
    And Device is set up to use fingerprint or faceID biometrics
    And user is logged in successfully
    And user is on the Dashboard screen
    And user opens the web app
    And user enters username and clicks Next
    And user enters password and clicks Sign in
    And user sees options for 2FA authentication methods
    When user opts to use push notification on their device
    And user sees the device selection page
    And user selects device to send the push notification to
    And user sees Check your device page on web app
    And user receives a push notification on the device
    And user selects the push notification
    And Confirm web login screen is displayed with an auth code and options to Approve and Reject
    And the auth code matches the code on web app
    And user taps Approve
    And Input your Passcode screen is displayed
    And provides valid passcode on Input your Passcode screen
    Then Success screen is displayed with suitable message to say that Web login was successful
    And user can tap Done to dismiss the Success screen on device
    And user is logged in and sees Dashboard page on the web app
