Feature: Transactions List & Details

  Background:
    Given the available environments are:
      | Environment       | Prefix                | Default Password  |
      | mb-stg            | ref-mb-stg-           | Pass1234          |
      | mb-stable         | ref-mb-stable-        | Pass1234          |
    And the following test user is available:
      | Persona           | Full Name             | Username          |
      | US Persona        | Android US Automation     | and-us            |
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stable-and-us" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen

  Scenario: Change the transaction category
    When the user taps on the "Accounts" button in the bottom navigation bar
    Then the "Accounts" screen is displayed
    When the user taps on the first account from the list
    Then the "Account Overview Details" screen is displayed
    When the user taps on the first transaction from the list
    Then the "Transaction Details" screen is displayed
    When the user taps on the category chip view with edit button
    Then the "Change Transaction Category" screen is displayed with nested views for categories and subcategories
    And the current transaction category is selected by default with a checkmark
    When user taps on search icon in menu bar
    Then the search input field is displayed
    When the user enters random category from the list(Savings, Gifts, Refunds/Adjustments, Advertising, Securities Trades) into the search input field
    Then the list of categories is filtered to show results that match the search term
    When the user taps on category from the list
    Then the newly selected category is highlighted with a checkmark
    When the user taps on "Confirm" button
    Then the category is successfully changed
    And the user is redirected back to the "Transaction Details" screen
    And the new category "Savings" is displayed in the transaction details category chip view