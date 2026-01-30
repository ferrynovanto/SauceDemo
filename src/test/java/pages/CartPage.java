package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {
  WebDriver driver;
  WebDriverWait wait;

  public CartPage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
  }

  By cartBtn = By.xpath("//*[@data-test='shopping-cart-link']");
  By cartTitle = By.xpath("//span[normalize-space()='Your Cart']");
  By productNames = By.xpath("//div[@data-test='inventory-item-name']");

  public void clickCartBtn() {
    driver.findElement(cartBtn).click();
  }

  public boolean isCartTitleVisible() {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(cartTitle)).isDisplayed();
  }

  public boolean isProductAtCartPage(String productName) {
    List<WebElement> products = driver.findElements(productNames);
    for (WebElement product : products) {
      if (product.getText().contains(productName)) {
        return true;
      }
    }

    return false;
  }
}