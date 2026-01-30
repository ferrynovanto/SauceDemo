Feature: Add to Cart Items from SauceDemo Website

  @Regression @Cart
  Scenario Outline: User is able to Add '<productName>' to Cart
    Given user login into the SauceDemo website with '<username>' username and '<password>' password
    Then user is in the login state of the SauceDemo website

    When user clicks the Add to Cart button for item '<productName>'
    Then user may see the Remove button for '<productName>' in the Product Card
    And user may see the '<expectedQuantity>' in the Cart icon

    When user opens the Cart Page
    Then user is at the Cart Page
    And user may see the '<productName>' as one of the products

    Examples:
      | username      | password     | productName              | expectedQuantity |
      | standard_user | secret_sauce | Sauce Labs Backpack      | 1                |
      | standard_user | secret_sauce | Sauce Labs Fleece Jacket | 1                |

  @Regression @About
  Scenario Outline: User is able to Access the About Page
    Given user login into the SauceDemo website with '<username>' username and '<password>' password
    Then user is in the login state of the SauceDemo website

    When user clicks the hamburger menu
    And user clicks the About button
    Then user is at the 'saucelabs.com' page

    Examples:
      | username      | password     |
      | standard_user | secret_sauce |