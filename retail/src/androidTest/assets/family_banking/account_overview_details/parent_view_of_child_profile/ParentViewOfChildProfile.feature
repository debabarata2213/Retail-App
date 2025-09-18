Feature: Account Overview & Details

  Scenario: Parent View of Child Profile (Parent Login)
    Given the following users are available
      """
      | Full Name                      | Username        | Passcode |
      | Identity Mobile Family         | idmob-family     | 00888 |
      | Identity Mobile Junior         | idmob-junior     | 00888 |
      """
    And child user is previously onboarded
      """
      Child user can be onboarded via Bootstrap Job or through the parent app
      For instructions via parent app, see feature "OnboardANewKid"
      """
    And parent user opens app
    And the app is registered with Passcode authenticator only after skipping biometrics
     """
     For instructions to register with Passcode
     please see feature "CreateAPasscode" or scenario "Create a passcode"
     """
    And parent user is logged in successfully
    And parent user is on the Dashboard screen
    And parent user taps on Account option from the bottom navigation
    And parent user taps on the Family option from the Header Navigation
    When parent user selects the child displayed on Participants Account List screen
    And Child Accounts Dashboard is displayed
    And parent user taps on the child's profile icon (top right corner)
    Then Child's User Profile screen is displayed with child's Email address, Phone number and Postal address
