package tests;

import org.testng.ITestContext;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import core.BaseTest;
import pages.InteractionsPage;

public class InteractionsTest extends BaseTest {

    @Test(groups = {"high"})
    @Parameters({"browser"})
    public void dragAndDropStaticSuccessfully(
            String browser,
            ITestContext context
    ) {

        InteractionsPage interactionsPage = new InteractionsPage();

        logStep("Step 1: Open interactions page");
        interactionsPage.openPage(
                "https://demo.automationtesting.in/Static.html"
        );

        logStep("Step 2: Drag Angular into gray box");
        interactionsPage.dragAndDropItem("angular");

        logStep("Step 3: Drag MongoDB into gray box");
        interactionsPage.dragAndDropItem("mongo");

        logStep("Step 4: Drag Node.js into gray box");
        interactionsPage.dragAndDropItem("node");

        logStep("Step 5: Log test parameters");
        logStep("Step 5.1: Browser parameter from XML: " + browser);
        logStep("Step 5.2: Current test name: " + context.getCurrentXmlTest().getName());
    }
}