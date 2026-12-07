Feature: Shopsphere order placement
  As a customer
  I want to place an order
  So that I can purchase items
Scenario Outline: Reject an invalid order quantity
  When I place an order for product with quantity<quantity>
  Then the response status should be 400
  And the error message should contain "quantity"

  Examples:
  |quantity|
  |0       |
  |11      |
