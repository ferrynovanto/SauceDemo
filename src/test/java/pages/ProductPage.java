package pages;

import base.BasePage;
import org.openqa.selenium.By;

public class ProductPage extends BasePage {

  By shoppingCartBadge = By.xpath("//*[@data-test='shopping-cart-badge']");
  By hamburgerMenuBtn = By.id("react-burger-menu-btn");
  By aboutBtn = By.id("about_sidebar_link");

  public String constructDataTestName(String productName) {
    return productName.toLowerCase().trim().replaceAll("\\s+", "-");
  }

  public void clickAddToCartProduct(String productName) {
    String dataTest = constructDataTestName(productName);
    By locator = By.cssSelector(String.format("[data-test='add-to-cart-%s']", dataTest));
    click(locator);
  }

  public boolean isRemoveBtnVisible(String productName) {
    String dataTest = constructDataTestName(productName);
    By locator = By.cssSelector(String.format("[data-test='remove-%s']", dataTest));
    return isElementVisible(locator);
  }

  public boolean isProductQtyMatch(String quantity) {
    return getText(shoppingCartBadge).equals(quantity);
  }

  public void clickHamburgerMenuBtn() {
    click(hamburgerMenuBtn);
  }

  public void clickAboutBtn() {
    click(aboutBtn);
  }

  public boolean isUserAtAboutPage (String url) {
    return isCurrentUrlMatch(url);
  }
}