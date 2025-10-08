Feature: Place the order for products

  @SmokeTest
  Scenario Outline: Checkout feature for products
    Given user is on GreenKart landing page new
    When user searched with shortname <Name> and extracted actual name of product new
    And added 3 items of the selected product to cart new
    Then user proceeds to checkout and validate the <Name> items in checkout page new
    And verify user has ability to enter promo code <Promo Code> and place the order new
    And verify if the order is placed successfully new

    Examples:
      | Name | Promo Code         |
      | Tom  | rahulshettyacademy |