package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class LoginPage {
  WebDriver driver;
  WebDriverWait wait;

  public LoginPage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
  }

  By usernameField = By.id("user-name");
  By passwordField = By.id("password");
  By loginBtn = By.id("login-button");
  By productsPageTitle = By.xpath("//*[normalize-space()='Products']");

  public void loginIntoSauceDemo(String username, String password) {
    wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username);
    driver.findElement(passwordField).sendKeys(password);
    driver.findElement(loginBtn).click();
  }

  public boolean isUserLoginIntoSauceDemo() {
    try {
      return wait.until(ExpectedConditions.visibilityOfElementLocated(productsPageTitle))
          .isDisplayed();
    } catch (TimeoutException e) {
      return false;
    }
  }
}