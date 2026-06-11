package step_definitions;

import core.TestSetting;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.testng.Assert;

import pages.WidgetsPage;

public class DatePickerSteps {

    private final WidgetsPage widgetsPage =
            new WidgetsPage();

    @Given("user navigates to Date Picker page")
    public void userNavigatesToDatePickerPage() {

        widgetsPage.openPage(
                TestSetting.getBaseUrl()
                        + "/Datepicker.html"
        );
    }

    @When("user selects {string} from date picker")
    public void userSelectsFromDatePicker(
            String date
    ) {

        widgetsPage.openDatePickerDisabled();

        widgetsPage.selectDate(date);
    }

    @Then("selected date should be {string}")
    public void selectedDateShouldBe(
            String expectedDate
    ) {

        String actualDate =
                widgetsPage.getSelectedDate();

        Assert.assertEquals(
                actualDate,
                expectedDate
        );
    }
}