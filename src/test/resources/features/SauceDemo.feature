Feature: Add to Cart Items from SauceDemo Website

  Background:
    Given user login into the SauceDemo website with valid credentials
    Then user is in the login state of the SauceDemo website

  @Regression @Cart
  Scenario Outline: User is able to Add '<productName>' to Cart
    Given user clicks the Add to Cart button for item '<productName>'
    Then user may see the Remove button for '<productName>' in the Product Card
    And user may see the '<expectedQuantity>' in the Cart icon

    When user opens the Cart Page
    Then user is at the Cart Page
    And user may see the '<productName>' as one of the products

    Examples:
      | productName              | expectedQuantity |
      | Sauce Labs Backpack      | 1                |
      | Sauce Labs Fleece Jacket | 1                |

  @Regression @About
  Scenario: User is able to Access the About Page
    When user clicks the hamburger menu
    And user clicks the About button
    Then user is at the 'saucelabs.com' page