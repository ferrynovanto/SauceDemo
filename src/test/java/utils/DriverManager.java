package utils;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.HashMap;
import java.util.Map;

public class DriverManager {

  private static WebDriver driver;

  public static void initDriver() {
    if (driver != null)
      return;

    String browser = System.getProperty("browser", "chrome").toLowerCase();
    boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

    switch (browser) {

      case "firefox":
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions fOptions = new FirefoxOptions();
        if (headless)
          fOptions.addArguments("-headless");
        FirefoxProfile profile = new FirefoxProfile();
        profile.setPreference("dom.webnotifications.enabled", false);
        profile.setPreference("signon.rememberSignons", false);
        profile.setPreference("network.http.phishy-userpass-length", 255);
        fOptions.setProfile(profile);
        driver = new FirefoxDriver(fOptions);
        break;

      case "chrome":
      default:
        WebDriverManager.chromedriver().setup();
        ChromeOptions cOptions = new ChromeOptions();
        cOptions.addArguments("--incognito");
        cOptions.addArguments("--start-maximized");
        cOptions.addArguments("--disable-notifications");
        cOptions.addArguments(
            "--disable-features=AutofillServerCommunication,PasswordManagerRedesign,PasswordLeakDetection,PasswordManagerOnboarding,SafetyCheck,ChromePasswordManagerUI");
        cOptions.setPageLoadStrategy(PageLoadStrategy.EAGER);
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.default_content_setting_values.notifications", 2);
        prefs.put("profile.password_manager_leak_detection", false);
        cOptions.setExperimentalOption("prefs", prefs);
        if (headless)
          cOptions.addArguments("--headless=new");
        driver = new ChromeDriver(cOptions);
        break;
    }

    driver.manage().window().maximize();
  }

  public static WebDriver getDriver() {
    return driver;
  }

  public static void quitDriver() {
    if (driver != null) {
      driver.quit();
      driver = null;
    }
  }
}