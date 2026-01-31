package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductPage;
import utils.DriverManager;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class ProductSteps {
  ProductPage productPage;

  public ProductSteps() {
    productPage = new ProductPage(DriverManager.getDriver());
  }

  @Given("user clicks the Add to Cart button for item {string}")
  public void userClicksTheAddToCartButtonForItemItemName(String productName) {
    productPage.clickAddToCartProduct(productName);
  }

  @Then("user may see the Remove button for {string} in the Product Card")
  public void userMaySeeTheRemoveButtonForItemNameInTheProductCard(String productName) {
    assertThat("Remove button for " + productName + " is not visible",
        productPage.isRemoveBtnVisible(productName),
        equalTo(true));
  }

  @And("user may see the {string} in the Cart icon")
  public void userMaySeeTheExpectedQuantityInTheCartIcon(String quantity) {
    assertThat("The quantity does not match with the requirement, which is " + quantity,
        productPage.isProductQtyMatch(quantity),
        equalTo(true));
  }

  @Given("user clicks the hamburger menu")
  public void userClicksTheHamburgerMenu() {
    productPage.clickHamburgerMenuBtn();
  }

  @When("user clicks the About button")
  public void userClicksTheAboutButton() {
    productPage.clickAboutBtn();
  }

  @Then("user is at the {string} page")
  public void userIsAtTheSaucelabsComPage(String url) {
    assertThat("User is not at the About Page", productPage.isUserAtAboutPage(url), equalTo(true));
  }
}