package base;

import org.openqa.selenium.WebDriver;
import utils.DriverManager;

public abstract class BaseSteps {
  WebDriver driver;

  protected BaseSteps() {
    this.driver = DriverManager.getDriver();
  }
}
