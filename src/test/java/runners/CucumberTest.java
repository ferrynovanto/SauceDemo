package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.Test;

@Test
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"steps", "hooks"},
    //tags = "@Regression",
    plugin = {
        "pretty",
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
        "rerun:target/rerun.txt"
    },
    monochrome = true
)
public class CucumberTest extends AbstractTestNGCucumberTests {
}
