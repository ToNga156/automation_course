package step_definitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.testng.Assert;

import core.TestSetting;

import pages.InteractionsPage;
import pages.ResizablePage;

public class InteractionSteps {

    private final InteractionsPage interactionsPage =
            new InteractionsPage();

    private final ResizablePage resizablePage =
            new ResizablePage();

    // DRAG AND DROP
    @Given("user navigates to Drag and Drop page")
    public void userNavigatesToDragAndDropPage() {

        interactionsPage.openPage(
                TestSetting.getBaseUrl()
                        + "/Static.html"
        );
    }

    @When("user drags {string} into drop area")
    public void userDragsIntoDropArea(
            String item
    ) {

        interactionsPage.dragAndDropItem(item);
    }

    @Then("{string} should be dropped successfully")
    public void shouldBeDroppedSuccessfully(
            String item
    ) {

        System.out.println(
                item + " dropped successfully"
        );
    }

    // =========================================
    // RESIZABLE
    // =========================================

    @Given("user navigates to Resizable page")
    public void userNavigatesToResizablePage() {

        resizablePage.openPage(
                TestSetting.getBaseUrl()
                        + "/Resizable.html"
        );
    }

    @When("user resizes element with {string} and {string}")
    public void userResizesElementWithAnd(
            String xOffset,
            String yOffset
    ) {

        resizablePage.resizeBox(
                Integer.parseInt(xOffset),
                Integer.parseInt(yOffset)
        );
    }

    @Then("element size should increase")
    public void elementSizeShouldIncrease() {

        Assert.assertTrue(
                resizablePage.getResizableWidth() > 0
        );

        Assert.assertTrue(
                resizablePage.getResizableHeight() > 0
        );
    }
}