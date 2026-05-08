package runners;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        plugin = {"json:target/result/automation/cucumber-report.json", "html:target/result/automation/cucumber-report.html"},
        features = "src/test/resources/features",
        glue = "steps",
        tags = "@bagas"
)
public class TestRunner2 extends BaseTestRunner {
}
