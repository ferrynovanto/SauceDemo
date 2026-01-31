# SauceDemo Automation Test Suite

**Automation test suite for [SauceDemo](https://www.saucedemo.com/) built using Selenium, Cucumber,
TestNG, and Allure.**

---

## 1. Project Overview

**Goal:** Automate the user flows on the Swag Labs (SauceDemo) e-commerce platform.

### Key Scenarios Covered

1. **Add to Cart (Backpack):** Adding "Sauce Labs Backpack" to the cart and verifying the cart
   badge.
2. **Add to Cart (Fleece Jacket):** Adding "Sauce Labs Fleece Jacket" to the cart and verifying the
   cart badge.
3. **Navigation:** Accessing the "About" page via the hamburger menu and verifying the external URL.

### Tech Stack

| Component       | Technology       | Version |
|:----------------|:-----------------|:--------|
| **Language**    | Java             | 21      |
| **Web Driver**  | Selenium         | 4.39.0  |
| **BDD Engine**  | Cucumber         | 7.33.0  |
| **Test Runner** | TestNG           | 7.10    |
| **Reporting**   | Allure           | 2.32.0  |
| **Driver Mgmt** | WebDriverManager | 6.3.3   |

---

## 2. Framework Structure

```text
src/test/java/
├── config/      # Config retrieval from the .env file
├── hooks/       # Cucumber Hooks (Setup & Teardown management)
├── pages/       # Page Object Classes (Locators & Actions)
├── runners/     # Cucumber TestNG Runner configuration
├── steps/       # Step Definitions mapping Gherkin to Java
└── utils/       # DriverManager (Browser setup & Config)

src/test/resources/
├── features/         # Gherkin .feature files
├── allure.properties # Allure reporting configuration
```

---

## 3. Prerequisites & Installation

**Requirements**

1. Java 21 (or compatible JDK)
2. Maven installed and configured in system path
3. Browsers: Chrome and/or Firefox (Latest stable versions)

**Installation**

```text
mvn clean install
# Or to force update dependencies:
mvn clean verify
```

**Key Dependencies (pom.xml)**
<dependency>
<groupId>org.seleniumhq.selenium</groupId>
<artifactId>selenium-java</artifactId>
<version>4.39.0</version>
</dependency>

```
<dependency>
    <groupId>io.cucumber</groupId>
    <artifactId>cucumber-java</artifactId>
    <version>7.33.0</version>
</dependency>

<dependency>
    <groupId>io.cucumber</groupId>
    <artifactId>cucumber-testng</artifactId>
    <version>7.33.0</version>
</dependency>

<dependency>
    <groupId>io.qameta.allure</groupId>
    <artifactId>allure-cucumber7-jvm</artifactId>
    <version>2.32.0</version>
</dependency>

<dependency>
    <groupId>org.testng</groupId>
    <artifactId>testng</artifactId>
    <version>7.10</version>
</dependency>

<dependency>
    <groupId>io.github.bonigarcia</groupId>
    <artifactId>webdrivermanager</artifactId>
    <version>6.3.3</version>
</dependency>

<dependency>
    <groupId>io.github.cdimascio</groupId>
    <artifactId>java-dotenv</artifactId>
    <version>5.2.2</version>
</dependency>
```

---

## 4. Browser Configuration

The framework uses DriverManager to handle browser sessions, clean profiles, and suppress popups.
You can configure execution via command-line system properties.

| Parameter | Default | Options         | Description                         |
|:----------|:--------|:----------------|:------------------------------------|
| browser   | chrome  | chrome, firefox | Sets the target browser.            |
| headless  | false   | true, false     | Runs browser in background (no UI). |

### Execution Examples

**Run Chrome (Normal Mode)**

```text
mvn test
```

**Run Chrome (Headless Mode)**

```text
mvn test -Dheadless=true
```

**Run Firefox**

```text
mvn test -Dbrowser=firefox
```

---

## 5. Running Tests

**Run All Scenarios**

```text
mvn test
```

### Run Specific Scenarios (Tags)

**Use Cucumber tags to filter tests:**

```text
# Run only Add to Cart scenarios
mvn clean test -Dcucumber.filter.tags="@Cart"

# Run only About Page navigation
mvn clean test -Dcucumber.filter.tags="@About"
```

---

## 6. Test Reports (Allure)

Allure reports are generated automatically after every run in the **target/allure-results**
directory. Failed tests will automatically attach screenshots to the report.

#### To view the interactive HTML report:

```text
mvn allure:serve
```

To stop viewing the report using CLI command:

```text
CTRL + C
```

---

## 7. Feature Files & Tags

Scenarios are written in Gherkin syntax within

```text
src/test/resources/features/SauceDemo.feature
```

Example Usage:

```text
  @Regression @About
  Scenario Outline: User is able to Access the About Page
    Given user login into the SauceDemo website with '<username>' username and '<password>' password
    Then user is in the login state of the SauceDemo website

    When user clicks the hamburger menu
    And user clicks the About button
    Then user is at the 'saucelabs.com' page

    Examples:
      | username      | password     |
      | standard_user | secret_sauce |
```

Specify your @Tags needed through the: **src/test/java/runners/CucumberRunner.java** if you want to
run the test by Run/Debug Configuration

```text
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"steps", "hooks"},
    tags = "@Regression",
    plugin = {
        "pretty",
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
    },
    monochrome = true
)
```