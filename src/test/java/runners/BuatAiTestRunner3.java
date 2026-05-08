package runners;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        plugin = {"json:target/result/BuatAi3/cucumber-report.json", "html:target/result/BuatAi3/cucumber-report.html"},
        features = "src/test/resources/features",
        glue = "steps",
        tags = "@gizkara"
)
public class BuatAiTestRunner3 extends BaseTestRunner {
}