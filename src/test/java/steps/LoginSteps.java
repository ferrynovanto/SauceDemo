package steps;

import config.EnvConfig;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.LoginPage;
import utils.DriverManager;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class LoginSteps {
  LoginPage loginPage;

  public LoginSteps() {
    loginPage = new LoginPage(DriverManager.getDriver());
  }

  @Then("user is in the login state of the SauceDemo website")
  public void userIsInTheLoginStateOfTheSauceDemoWebsite() {
    assertThat("User is not login into the SauceDemo website",
        loginPage.isUserLoginIntoSauceDemo(),
        equalTo(true));
  }

  @Given("user login into the SauceDemo website with valid credentials")
  public void userLoginIntoTheSauceDemoWebsiteWithValidCredentials() {
    String username = EnvConfig.get("SAUCE_VALID_USERNAME");
    String password = EnvConfig.get("SAUCE_VALID_PASSWORD");

    loginPage.loginIntoSauceDemo(username, password);
  }
}