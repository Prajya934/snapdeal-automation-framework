
Feature: Snapdeal Product Search

  As a customer
  I want to search for products on Snapdeal
  So that I can find products according to my requirements

  Background:
    Given User opens the Snapdeal homepage

  @smoke @regression
  Scenario: Verify Snapdeal homepage
    Then Homepage should be displayed
    And Search box should be available

  @smoke @regression
  Scenario: Search for a valid product
    When User searches for "Laptop"
    Then Search results should be displayed
    And Products should be available

  @regression @datadriven
  Scenario Outline: Search for multiple products
    When User searches for "<ProductName>"
    Then Search results should be displayed
    And Products should be available

    Examples:
      | ProductName |
      | Laptop      |
      | Mobile      |
      | Shoes       |
      | Watch       |

  @regression @pricefilter
  Scenario Outline: Verify product price filter
    When User searches for "<ProductName>"
    And User applies price filter from <MinPrice> to <MaxPrice>
    Then All product prices should be within <MinPrice> and <MaxPrice>

    Examples:
      | ProductName | MinPrice | MaxPrice |
      | Laptop      | 300      | 700      |
      | Mobile      | 500      | 1000     |
      | Shoes       | 200      | 800      |
