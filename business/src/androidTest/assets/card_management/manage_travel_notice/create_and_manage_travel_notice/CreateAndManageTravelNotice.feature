Feature: Manage travel notice
  Background:
    Given the testing environment is set up
    And the available environments are:
      | Environment  | Prefix           | Default Password |
      | mb-stg       | ref-mb-stg-      | Pass1234         |
      | mb-stable    | ref-mb-stable-   | Pass1234         |
    And the following test user is available:
      | Persona          | Full Name     | Username     |
      | Super Persona    | Kristelcfo    | kristel   |
    And the user has at least one Active card
    When the user navigates to the login screen
    Then the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-kristel" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen
    And dashboard elements are displayed such as cards tile, latest transactions tile, bottom and header navigation bars etc.

  Scenario: Create and manage travel notice
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then the "Accounts" screen is opened
    When the user taps on the "Cards" tab in the top navigation bar
    Then the "Card details" screen is opened
    When the user switches to the Active card using cards carousel
    Then the "Travel notice" option is displayed on the "Card details" screen
    And contains a plane icon and the "Prevent fraud alerts during your travels by setting a travel notice" description text
    When the user taps on the "Travel notice" option on the "Card details" screen
    Then the "Travel notice" screen is opened
    When the "Travel notice" screen doesn't have any travel notices
    Then the "+ Create new" button is displayed
    When the "Travel notice" screen has at least one travel notice
    Then the "+" button in the top navigation is displayed
    When the user taps on the "+ Create new" (or "+") button
    Then the "Travel notice details" screen is opened
    And contains the "Destination(s)" section with the "Select countries and states" button
    And contains the "Departure date" datepicker field
    And contains the "Return date" datepicker field
    And contains the "Contact number (optional)" field with information text under it
    And contains the "Continue" button
    When the user taps on the "Select countries and states" button in the "Destination(s)" section
    Then the "Destination(s)" screen is opened
    And contains a list of destinations
    And contains the "Close" (cross) button
    And contains the "Done" button
    When the user selects "Afghanistan", "Alabama (USA)" and "Alaska (USA)" destinations on the "Destination(s)" screen
    Then the "Afghanistan", "Alabama (USA)" and "Alaska (USA)" destinations are selected
    When the user taps on the "Done" button on the "Destination(s)" screen
    Then the "Travel notice details" screen is opened
    And the recently selected "Afghanistan", "Alabama (USA)" and "Alaska (USA)" destinations are displayed in the "Destination(s)" section as badges
    And each badge has a destination name and cross icon
    And the "Edit" button is displaye in the "Destination(s)" section
    When the user taps on the cross icon for the badge with the "Alaska (USA)" destination name
    Then the "Alaska (USA)" destination is removed from the "Destination(s)" section
    When the user taps on the "Departure date" date picker field
    Then the date picker is opened with the preselected current date
    And dates earlier than the current date are disabled in the Date picker
    When the user selects the date (current date + 1 day) in the date picker
    And the user taps on "OK" button in the date picker
    Then the selected date is displayed in the "Departure date" field in format "MMM dd, yyyy" (e.g. "Apr 19, 2025")
    When the user taps on the "Return date" field
    Then the date picker is opened with the preselected date ("Departure date")
    And dates earlier than the "Departure date" are disabled in the Date picker
    When the user selects the date ("Departure date" + 1 day) in the date picker
    And the user taps on "OK" button in the date picker
    Then the selected date is displayed in the "Return date" field in format "MMM dd, yyyy" (e.g. "Apr 20, 2025")
    When the user taps on the "Contact number (optional)" field
    Then the keyboard is opened
    When the User enters the "0987654321" number to the "Contact number (optional)" field
    Then the entered number ("0987654321") is displayed in the "Contact number (optional)" field
    When the user taps on the "Continue" button
    Then the "Select cards" screen is opened
    And contains the "Back" (arrow) button
    And contains "Select all cards" toggle button
    And contains all active cards grouped by card type
    And contains the "Review travel notice" button
    When the user taps on the toggle (and changes it to on state) for at least one card
    And the user taps on the "Review travel notice" button
    Then the "Review travel notice" screen is opened
    And contains the "Back" (arrow) button
    And contains the "Travel details" section with the updated Destinations, Departure date, Return date, and Contact number
    And contains the "Selected cards" section with the selected cards
    And contains the "Create travel notice" button
    When the user taps on the "Create travel notice" button
    Then the success screen is opened
    And contains the "Travel notice created" title
    And contains the "Your cards are now ready to be used abroad" message
    And contains the "Done" button
    And contains the "Close" button (Android only)
    When the user taps on the "Done" button
    Then the "Travel notice" screen is opened
    And the list with travel notices is displayed
    And created travel notice contains a plane icon, the departure and return dates (e.g. "Apr 19, 2025 - Apr 20, 2025"), a bin (delete) icon, destinations (e.g. "Afghanistan, Alabama (USA)"), the phone number (e.g. "0987654321")