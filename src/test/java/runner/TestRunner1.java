package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features/Flipkart.feature",
    glue = "stepDefinition",    // fixed package name
    plugin = {
        "pretty",
        "html:target/cucumber-reports/flipkart-report.html"
    },
    monochrome = true,
    tags = "@flipkart"
)
public class TestRunner1 extends AbstractTestNGCucumberTests {
}