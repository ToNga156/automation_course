package step_definitions;

import core.TestSetting;

import io.cucumber.java.en.Given;

import pages.BasePage;

public class CommonSteps {

    private final BasePage basePage =
            new BasePage();

    @Given("user opens Automation Testing demo site")
    public void userOpensAutomationTestingDemoSite() {

        basePage.openPage(
                TestSetting.getBaseUrl()
        );
    }
}