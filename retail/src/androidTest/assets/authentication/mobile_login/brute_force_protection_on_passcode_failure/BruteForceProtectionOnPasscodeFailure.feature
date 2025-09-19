Feature: Mobile login

  Scenario: Brute force protection on passcode failure
    Given the following users are available
      """
      Manual test user:
      | Full Name                      | Username        | Passcode  |
      | Identity Mobile Manual         | idmob-manual    | 00888     |
      
      Auto test users:
      | Full Name                      | Username        | Passcode  |
      | Identity Android Bruteforce    | and-id-bf       | 00888     |
      | Identity iOS Bruteforce        | ios-id-bf       | 00888     |
      """
    And BE is configured for temporary or permanent lockout
     """
     On Admin Console, Brute Force Mode is set to Lockout permanently or Lockout temporarily under  
     Realm settings > Security defenses > Brute force detection
     Max login failures is 3 attempts by default 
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
    And Passcode Login screen is displayed
    When user provides invalid Passcode multiple times
    And user sees error for incorrect passcode and remaining attempts
    And brute force limit is reached after the third attempt
    """
    Brute force limit is dependent on the default Max login failure config of 3 attempts
    """
    Then the user account is blocked temporarily or permanently depending on BE configuration
    And suitable message is displayed for user to say that account has been locked
    """
    Permanent lockout: Your account has been locked
    Temporary lockout: Your account has been temporarily locked
    To unlock the user:
    Log in to Employee web application with bank admin user credentials
    e.g. ref-mb-stable-fisa01 and Pass1234
    Search for user via username
    e.g. ref-mb-stable-idmob-manual
    Select user in results list and click "Open Profile" button
    Click unlock user, provide a reason and click unlock
    """
