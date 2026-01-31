package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;
import utils.DriverManager;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class CartSteps {
  CartPage cartPage;

  public CartSteps() {
    cartPage = new CartPage(DriverManager.getDriver());
  }

  @When("user opens the Cart Page")
  public void userOpensTheCartPage() {
    cartPage.clickCartBtn();
  }

  @Then("user is at the Cart Page")
  public void userIsAtTheCartPage() {
    assertThat("User is not at the Cart Page", cartPage.isCartTitleVisible(), equalTo(true));
  }

  @And("user may see the {string} as one of the products")
  public void userMaySeeTheItemNameAsOneOfTheProducts(String productName) {
    assertThat("The Cart does not contain product name of " + productName,
        cartPage.isProductAtCartPage(productName),
        equalTo(false));
  }
}