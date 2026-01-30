package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public class ProductPage {
  WebDriver driver;
  WebDriverWait wait;

  By shoppingCartBadge = By.xpath("//*[@data-test='shopping-cart-badge']");
  By hamburgerMenuBtn = By.id("react-burger-menu-btn");
  By aboutBtn = By.id("about_sidebar_link");

  public ProductPage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
  }

  public String constructDataTestName(String productName) {
    return productName.toLowerCase().trim().replaceAll("\\s+", "-");
  }

  public void clickAddToCartProduct(String productName) {
    String dataTest = constructDataTestName(productName);
    By locator = By.cssSelector(String.format("[data-test='add-to-cart-%s']", dataTest));
    wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
  }

  public boolean isRemoveBtnVisible(String productName) {
    String dataTest = constructDataTestName(productName);
    By locator = By.cssSelector(String.format("[data-test='remove-%s']", dataTest));

    try {
      return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
    } catch (TimeoutException e) {
      return false;
    }
  }

  public boolean isProductQtyMatch(String quantity) {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(shoppingCartBadge))
        .getText()
        .equals(quantity);
  }

  public void clickHamburgerMenuBtn() {
    wait.until(ExpectedConditions.elementToBeClickable(hamburgerMenuBtn)).click();
  }

  public void clickAboutBtn() {
    wait.until(ExpectedConditions.elementToBeClickable(aboutBtn)).click();
  }

  public boolean isUserAtAboutPage (String url) {
    try {
      return wait.until(driver -> driver.getCurrentUrl().contains(url));
    } catch (Exception e) {
      return false;
    }
  }
}