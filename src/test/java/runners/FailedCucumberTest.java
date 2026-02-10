package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.Test;

@Test
@CucumberOptions(
    features = "@target/rerun.txt",
    glue = {"steps", "hooks"},
    //tags = "@Regression",
    plugin = {
        "pretty",
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
    },
    monochrome = true
)
public class FailedCucumberTest extends AbstractTestNGCucumberTests {
}
