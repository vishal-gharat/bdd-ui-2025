Feature: Search and place the order for products

  @E2ETest
  Scenario Outline: Search experience for product search in both Home and Offers pages
    Given user is on GreenKart landing page
    When user searched with shortname <Name> and extracted actual name of product
    Then user searched the same shortname <Name> in offers page to check if product exist

    Examples:
    | Name |
    | Tom  |
    | Beet |