package base;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverManager;

import java.time.Duration;

public abstract class BasePage {
  WebDriver driver;
  WebDriverWait wait;

  protected BasePage () {
    this.driver = DriverManager.getDriver();
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
  }

  protected void click(By locator) {
    wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
  }

  protected void waitUntilElementIsVisible(By locator) {
    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  protected boolean isElementVisible(By locator) {
    try {
      waitUntilElementIsVisible(locator);
      return true;
    } catch (TimeoutException e) {
      return false;
    }
  }

  protected String getText(By locator) {
    waitUntilElementIsVisible(locator);
    return driver.findElement(locator).getText();
  }

  protected boolean isCurrentUrlMatch(String url) {
    try {
      wait.until(driver -> driver.getCurrentUrl().contains(url));
      return true;
    } catch (Exception e) {
      return false;
    }
  }
}
