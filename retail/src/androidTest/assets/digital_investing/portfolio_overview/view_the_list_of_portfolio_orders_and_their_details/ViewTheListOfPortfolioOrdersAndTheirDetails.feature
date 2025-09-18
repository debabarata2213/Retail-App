Feature: Portfolio Overview
  Background:
    Given the available environments are:
      | Environment | Prefix          | Default Password |
      | mb-stg      | ref-mb-stg-      | Pass1234        |
      | mb-stable   | ref-mb-stable-   | Pass1234        |
    And the following test user is available:
      | Persona    | Full Name             | Username |
      | US Persona | Android US Automation | and-us   |
    And user has a portfolio with an Order
    #../../../order_initiation
    #/initiate_a_buy_sell_market_order
    #InitiateABuySellMarketOrder.feature
    And user navigates to the login screen
    And the login form is displayed with fields "Username" and "Password"
    When the user enters "ref-mb-stg-and-us" into the "Username" field
    And the user enters "Pass1234" into the "Password" field
    And the user clicks the "Log In" button
    Then the user should be logged in successfully
    And the user is redirected to the "Dashboard" screen

  Scenario: View the list of portfolio orders and their details
    When the user taps on the "Investing" button in the bottom navigation bar
    Then Investing Dashboard screen is displayed
    And Portfolio list is displayed
    When the user taps on "My Self Trading Portfolio" from Portfolio list
    Then Portfolio details screen is displayed
    And user can see Orders card with the list of available orders
    And every list item should display order data:
      | Logo              | logo                         |
      | Order name        | Buy market - Continental AG  |
      | Status            | Completed                    |
      #based on device locale settings price can be X,XXX.XX or X.XXX,XX
      | Price             | X,XXX.XX                     |
      #based on device locale settings shares can be 1,00 or 1.00
      | Shares            | 1.00 shares                  |

    And every list item should be clickable
    And if there are >3 orders in the portfolio
    Then the user should be able to see  "View all" link
    When user clicks on "View all" link
    Then user is navigated to the Orders screen
    And every list item should display order data:
      | Logo              | logo                        |
      | Order name        | Buy market - Continental AG |
      | Status            | Completed                   |
      #based on device locale settings price can be X,XXX.XX or X.XXX,XX
      | Price             | X,XXX.XX                    |
      #based on device locale settings shares can be 1,00 or 1.00
      | Shares            | 1.00 shares                 |

    When user clicks on the order item
    Then user is navigated to the Order details screen
    And user should be able to see order header
    And user should be able to see order details:
      | Market         | XETR                 |
      | Currency       | EUR                  |
      #based on device locale settings FX rate can be X.XX or X,XX
      | FX rate        | X.XX                 |
      #based on device locale settings Price can be X,XXX.XX or X.XXX,XX
      | Price average  | X,XXX.XX             |
      #based on device locale settings Total amount can be X,XXX.XX or X.XXX,XX
      | Total amount   | X,XXX.XX             |
      | Last update    | Mmm dd, yyyy - hh:mm |
      | Completed on   | Mmm dd, yyyy - hh:mm |