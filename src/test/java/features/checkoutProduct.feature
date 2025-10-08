Feature: Place the order for products

  @RegressionTest
  Scenario Outline: Checkout feature for products
    Given user is on GreenKart landing page
    When user searched with shortname <Name> and extracted actual name of product
    And added "3" items of the selected product to cart
    Then user proceeds to checkout and validate the <Name> items in checkout page
    And verify user has ability to enter promo code <Promo Code> and place the order
    And verify if the order is placed successfully

    Examples:
      | Name | Promo Code         |
      | Tom  | rahulshettyacademy |