package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepdefs", "utils"},

        plugin = {
                "pretty", // readable console output
                "html:target/ExtentReports", // default HTML report
                "json:target/cucumber.json" // useful for integrating with ExtentReports or other tools
        }


)

public class TestRunner extends AbstractTestNGCucumberTests {}