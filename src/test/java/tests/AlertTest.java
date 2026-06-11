package tests;

import java.util.UUID;

import org.testng.ITestContext;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import core.BaseTest;
import pages.AlertPage;

public class AlertTest extends BaseTest {

    @Test(groups = {"critical", "high"})
    @Parameters({"browser"})
    public void alertWithTextboxSuccessfully(
            @Optional("chrome") String browser,
            ITestContext context
    ) {

        logStep("Step 1: Browser parameter from XML: " + browser);
        logStep("Step 2: Current test name: " + context.getCurrentXmlTest().getName());

        AlertPage alertPage = new AlertPage();

        logStep("Step 3: Open alert page");
        alertPage.openPage(
                "https://demo.automationtesting.in/Alerts.html"
        );

        logStep("Step 4: Open textbox tab");
        alertPage.openAlertWithTextboxTab();

        logStep("Step 5: Open prompt alert");
        alertPage.openAlertWithTextbox();

        logStep("Step 6: Enter text");

        UUID randomUUID = UUID.randomUUID();
        String randomText = randomUUID.toString();

        alertPage.enterTextToAlert(randomText);

        logStep("Step 7: Verify prompt message");

        verifyEquals(
                alertPage.getPromptResultText(),
                "Hello " + randomText + " How are you today",
                "Verify prompt result"
        );

        logStep("Step 8: Log test parameters");
        logStep("Step 8.1: Browser parameter from XML: " + browser);
        logStep("Step 8.2: Current test name: " + context.getCurrentXmlTest().getName());
    }
}