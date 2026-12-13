Feature: Snapdeal Shopping Cart

  Background:
    Given User opens the Snapdeal homepage
    When User searches for "Laptop"
    And User selects the first product

  @smoke @regression @cart
  Scenario: Verify add to cart functionality
    When User adds the product to cart
    Then Product should be added successfully
    When User opens the shopping cart
    Then Product should be displayed in the cart

  @regression @cart @datatable
  Scenario: Verify cart quantity, subtotal and delivery
    When User adds the product to cart
    And User opens the shopping cart
    And User updates cart details
      | Field    | Value  |
      | Quantity | 2      |
      | Pincode  | 412412 |
    Then Cart quantity should be 2
    And Cart subtotal should be calculated correctly
    And Delivery information should be displayed

  @regression @cart
  Scenario: Verify product removal from cart
    When User adds the product to cart
    And User opens the shopping cart
    And User removes the product from cart
    Then Shopping cart should be empty
