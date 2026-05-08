package runners;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        plugin = {"json:target/result/BuatAi2/cucumber-report.json", "html:target/result/BuatAi2/cucumber-report.html"},
        features = "src/test/resources/features",
        glue = "steps",
        tags = "@Gizkara"
)
public class BuatAiTestRunner2 extends BaseTestRunner {
}
