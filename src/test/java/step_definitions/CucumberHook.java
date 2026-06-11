package step_definitions;

import core.DriverManager;
import core.ShareValueManager;
import core.TestSetting;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import io.qameta.allure.Allure;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;

public class CucumberHook {
    private long startTime;
    @Before
    public void setUp() {
        startTime = System.currentTimeMillis();
        new DriverManager(
                TestSetting.getBrowser(),
                TestSetting.isRemote()
        );
    }

    @After
    public void tearDown(Scenario scenario) {
        captureScreenshotIfFailed(scenario);
        logScenarioRunTime(scenario);
        ShareValueManager.clear();
        DriverManager.quitDriver();
    }

    private void captureScreenshotIfFailed(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Failed Screenshot", new ByteArrayInputStream(screenshot));
        }
    }

    private void logScenarioRunTime(Scenario scenario) {
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        String message = "Scenario: " + scenario.getName() + "\nRun Time: " + duration + " ms";
        Allure.addAttachment("Scenario Run Time", message);
        System.out.println(message);
    }
}