package steps;

import com.microsoft.playwright.Tracing;
import config.global.FlowControl;
import config.global.GlobalConfig;
import config.playwright.context.ActiveContext;
import config.playwright.context.BrowserContext;
import config.playwright.context.BrowserContextInitializer;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import testdata.ScenarioInformations;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collection;

public class Hooks {
    private Collection<String> tags = null;
    // track last feature identifier (using a feature-level tag like @test1, @test2)
    private static String lastFeature = null;

    /**
     * Will invoke before every scenario
     * @param scenario method
     */
    @Before
    public void setup(Scenario scenario) {
        tags = scenario.getSourceTagNames();

        // Determine a feature identifier from source tags (prefer tags that start with @test)
        String currentFeature = null;
        if (tags != null) {
            for (String t : tags) {
                if (t != null && t.startsWith("@test")) {
                    currentFeature = t;
                    break;
                }
            }
            if (currentFeature == null && !tags.isEmpty()) {
                // fallback to the first tag available (could be a feature-level tag)
                currentFeature = tags.iterator().next();
            }
        }

        // If feature changed from the last run, reset the browser context so the next feature starts fresh
        if (lastFeature != null && currentFeature != null && !lastFeature.equals(currentFeature)) {
            try {
                // Close existing browser context if present
                if (ActiveContext.getActiveBrowserContext() != null) {
                    ActiveContext.getActiveBrowserContext().close();
                    BrowserContext.setBrowserContextOne(null);
                }

                // Re-initialize a fresh browser context and active page
                BrowserContextInitializer.initializeBrowserContextOne();
                BrowserContextInitializer.initializeBrowserContextOnePage();

                System.out.println("Reset browser context due to feature change: " + lastFeature + " -> " + currentFeature);
            } catch (Exception e) {
                // Attach screenshot/trace if available for debugging, then fail fast so CI/local run shows a red failure
                try {
                    if (ActiveContext.getActivePage() != null) {
                        byte[] screenshot = ActiveContext.getActivePage().screenshot();
                        scenario.attach(screenshot, "image/png", "reset-failed-" + currentFeature);
                        if (GlobalConfig.SET_TRACING && ActiveContext.getActiveBrowserContext() != null) {
                            ActiveContext.getActiveBrowserContext().tracing().stop(new Tracing.StopOptions()
                                .setPath(Paths.get("target/trace/reset-failed-" + currentFeature + "-trace.zip")));
                        }
                    }
                } catch (Exception ignore) {
                    // ignore any errors while trying to attach debug artifacts
                }
                throw new RuntimeException("Failed to reset browser context on feature change: " + e.getMessage(), e);
            }
        }

        // update lastFeature for next checks
        if (currentFeature != null) {
            lastFeature = currentFeature;
        }

        if (FlowControl.isStrictFlow() && !FlowControl.isContinueFlow()) {
            if (ActiveContext.getActiveBrowserContext() == null || ActiveContext.getActiveBrowserContext().pages().isEmpty()) {
                BrowserContextInitializer.initializeBrowserContextOne();
                BrowserContextInitializer.initializeBrowserContextOnePage();
            }
        }

        System.out.println("\n" + scenario.getName() + " is started");
        ScenarioInformations.setScenarioName(scenario.getName());
        ScenarioInformations.setScenarioTags(scenario.getSourceTagNames());
    }

    /**
     * Will invoke after every scenario
     *
     * @param scenario method
     */
    @After
    public void cleanUp(Scenario scenario) {
        FlowControl.setContinueFlow(tags.contains("@continue"));
        FlowControl.setStrictFlow(true);
        if (scenario.isFailed()) {
            System.out.println(scenario.getName() + " is failed");
            try {
                if (ActiveContext.getActivePage() != null) {
                    byte[] screenshot = ActiveContext.getActivePage().screenshot();
                    // attach to cucumber (embedded)
                    try {
                        scenario.attach(screenshot, "image/png", scenario.getName());
                    } catch (Exception attachEx) {
                        System.err.println("Failed to attach screenshot to scenario: " + attachEx.getMessage());
                    }

                    // also write to disk so it is available to any reporter or manual inspection
                    try {
                        Path screenshotsDir = Paths.get("target/screenshots");
                        if (!Files.exists(screenshotsDir)) {
                            Files.createDirectories(screenshotsDir);
                        }
                        String safeName = scenario.getName().replaceAll("[^a-zA-Z0-9-_\\.]", "_");
                        Path screenshotPath = screenshotsDir.resolve(safeName + "-" + System.currentTimeMillis() + ".png");
                        Files.write(screenshotPath, screenshot);
                        System.out.println("Saved screenshot to: " + screenshotPath.toAbsolutePath());
                    } catch (Exception writeEx) {
                        System.err.println("Failed to write screenshot file: " + writeEx.getMessage());
                    }

                    if (GlobalConfig.SET_TRACING && ActiveContext.getActiveBrowserContext() != null) {
                        try {
                            ActiveContext.getActiveBrowserContext().tracing().stop(new Tracing.StopOptions()
                                    .setPath(Paths.get("target/trace/" + scenario.getName().replace(" ", "-").toLowerCase() + "-trace.zip")));
                        } catch (Exception tEx) {
                            System.err.println("Failed to stop tracing: " + tEx.getMessage());
                        }
                    }
                    try {
                        System.out.println("Failed URL is: " + ActiveContext.getActivePage().url());
                    } catch (Exception urlEx) {
                        // ignore if page is closed/unavailable
                    }
                } else {
                    System.out.println("Active page is null, cannot capture screenshot for: " + scenario.getName());
                }
            } catch (Exception e) {
                System.err.println("Error while capturing failure artifacts: " + e.getMessage());
            }
        }

        // We keep cleanup lightweight here. The feature-change context reset is handled in @Before to
        // ensure it happens once when the next feature starts.
        System.out.println(scenario.getName() + " is finished");
    }
}
