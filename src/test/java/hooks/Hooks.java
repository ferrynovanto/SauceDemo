package hooks;

import config.EnvConfig;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.DriverManager;

public class Hooks {

  @Before
  public void setup() {
    DriverManager.initDriver();
    DriverManager.getDriver().get(EnvConfig.getOrDefault("BASE_URL", "https://www.saucedemo.com"));
  }

  @After
  public void tearDown(Scenario scenario) {
    if (scenario.isFailed()) {
      byte[] screenshot =
          ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
      scenario.attach(screenshot, "image/png", "Failure Screenshot");
    }

    DriverManager.quitDriver();
  }
}