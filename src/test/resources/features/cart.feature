Feature: Shopping Cart
  As a customer
  I want to manage items, apply discount codes, and calculate shipping in my cart
  So that I know my exact order total before checkout

  Background:
    Given the cart is empty

  @smoke
  Scenario: Add one item to the cart
    When the customer adds 2 "Pen" to the cart
    Then the cart should contain 2 "Pen"
    And the subtotal should be $4.00

  @regression
  Scenario: Add the same item twice increases its quantity
    When the customer adds 2 "Notebook" to the cart
    And the customer adds 3 "Notebook" to the cart
    Then the cart should contain 5 "Notebook"
    And the subtotal should be $25.00

  @smoke
  Scenario: Remove an item from the cart
    Given the customer adds 1 "Backpack" to the cart
    And the customer adds 2 "Pen" to the cart
    When the customer removes "Backpack" from the cart
    Then the cart should not contain "Backpack"
    And the cart should contain 2 "Pen"

  @smoke
  Scenario: Empty cart total is zero
    Then the subtotal should be $0.00
    And the total should be $0.00

  @regression
  Scenario: Subtotal of mixed items using a data table
    When the customer adds these items:
      | item     | quantity |
      | Pen      | 3        |
      | Notebook | 2        |
      | Backpack | 1        |
    Then the subtotal should be $56.00
    And the shipping should be $0.00
    And the total should be $56.00

  @regression
  Scenario: Shipping is charged when discounted subtotal is below $50
    When the customer adds 1 "Backpack" to the cart
    Then the shipping should be $5.00
    And the total should be $45.00

  @regression
  Scenario: Shipping is free when discounted subtotal is $50 or more
    When the customer adds 1 "Headphones" to the cart
    Then the shipping should be $0.00
    And the total should be $60.00

  @negative
  Scenario: Adding quantity zero is refused
    When the customer tries to add 0 "Pen" to the cart
    Then an error "Quantity must be at least 1" should be raised

  @negative
  Scenario: Adding an eleventh unit of the same item is refused
    Given the customer adds 10 "Pen" to the cart
    When the customer tries to add 1 "Pen" to the cart
    Then an error "Maximum 10 of any one item allowed" should be raised
    And the cart should contain 10 "Pen"

  @negative
  Scenario: Removed item must not appear in the cart
    Given the customer adds 1 "Notebook" to the cart
    When the customer removes "Notebook" from the cart
    Then the cart should not contain "Notebook"
    And the cart should contain 0 "Notebook"

  @negative
  Scenario: Invalid discount code is refused
    Given the customer adds 1 "Backpack" to the cart
    When the customer tries to apply discount code "BADCODE"
    Then an error "Invalid code" should be raised

  @regression
  Scenario Outline: Discount codes and shipping boundary calculations
    When the customer adds <headphones> "Headphones" to the cart
    And the customer adds <backpacks> "Backpack" to the cart
    And the customer adds <notebooks> "Notebook" to the cart
    And the customer adds <pens> "Pen" to the cart
    And the customer applies discount code "<code>" if present
    Then the discounted subtotal should be <discountedSubtotal>
    And the shipping should be <shipping>
    And the total should be <total>

    Examples:
      | headphones | backpacks | notebooks | pens | code   | discountedSubtotal | shipping | total  |
      | 0          | 0         | 10        | 0    | SAVE10 | $45.00             | $5.00    | $50.00 |
      | 1          | 0         | 0         | 0    | SAVE10 | $54.00             | $0.00    | $54.00 |
      | 1          | 0         | 7         | 2    | SAVE20 | $99.00             | $0.00    | $99.00 |
      | 1          | 1         | 0         | 0    | SAVE20 | $80.00             | $0.00    | $80.00 |
      | 0          | 1         | 2         | 0    | NONE   | $50.00             | $0.00    | $50.00 |
      | 0          | 1         | 1         | 2    | NONE   | $49.00             | $5.00    | $54.00 |
