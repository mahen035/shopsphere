Feature: Product Catalogue
  As a Shopsphere customer
  I want to browse products
  So that I can choose an item to purchase

@Smoke
Scenario: View an existing product
  Given the product service is available
  When I retrieve the product catalogue
  Then the response status should be 200
  And the response should contain a product list

