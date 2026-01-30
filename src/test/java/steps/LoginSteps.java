package steps;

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

  @Given("user login into the SauceDemo website with {string} username and {string} password")
  public void userLoginIntoTheSauceDemoWebsiteWithUsernameAndPassword(String username,
      String password) {
    loginPage.loginIntoSauceDemo(username, password);
  }

  @Then("user is in the login state of the SauceDemo website")
  public void userIsInTheLoginStateOfTheSauceDemoWebsite() {
    assertThat("User is not login into the SauceDemo website",
        loginPage.isUserLoginIntoSauceDemo(),
        equalTo(true));
  }
}